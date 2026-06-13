package com.example.demofrontend.readinghistory.application;

import com.example.demofrontend.book.application.BookService;
import com.example.demofrontend.book.domain.Book;
import com.example.demofrontend.book.repository.BookRepository;
import com.example.demofrontend.readinghistory.domain.ReadingHistory;
import com.example.demofrontend.readinghistory.dto.HistoryDeleteRequest;
import com.example.demofrontend.readinghistory.dto.HistoryRequest;
import com.example.demofrontend.readinghistory.dto.ReadingHistoryResponse;
import com.example.demofrontend.readinghistory.repository.ReadingHistoryRepository;
import com.example.demofrontend.user.domain.User;
import com.example.demofrontend.user.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReadingHistoryService {

    private final ReadingHistoryRepository readingHistoryRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BookService bookService;

    public ReadingHistoryService(
        ReadingHistoryRepository readingHistoryRepository,
        UserRepository userRepository,
        BookRepository bookRepository,
        BookService bookService
    ) {
        this.readingHistoryRepository = readingHistoryRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.bookService = bookService;
    }

    public List<ReadingHistoryResponse> getHistory(Long userId) {
        User user = getUser(userId);
        return readingHistoryRepository.findByUserId(user.getId()).stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional
    public ReadingHistoryResponse upsertHistory(HistoryRequest request) {
        User user = getUser(request.getUserId());
        Book book = getBook(request.getBookId());

        ReadingHistory history = readingHistoryRepository.findByUserIdAndBookId(user.getId(), book.getId())
            .map(existing -> {
                existing.setStatus(request.getStatus());
                return existing;
            })
            .orElseGet(() -> new ReadingHistory(user, book, request.getStatus()));

        return toResponse(readingHistoryRepository.save(history));
    }

    @Transactional
    public void deleteHistory(HistoryDeleteRequest request) {
        getUser(request.getUserId());
        getBook(request.getBookId());

        ReadingHistory history = readingHistoryRepository.findByUserIdAndBookId(request.getUserId(), request.getBookId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro de historial no encontrado"));

        readingHistoryRepository.delete(history);
    }

    private ReadingHistoryResponse toResponse(ReadingHistory history) {
        return new ReadingHistoryResponse(
            history.getId(),
            history.getUser().getId(),
            bookService.toResponse(history.getBook()),
            history.getStatus()
        );
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    private Book getBook(Long bookId) {
        return bookRepository.findById(bookId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado"));
    }
}
