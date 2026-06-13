package com.example.demofrontend.book.application;

import com.example.demofrontend.book.domain.Book;
import com.example.demofrontend.book.dto.BookResponse;
import com.example.demofrontend.book.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> listBooks() {
        return bookRepository.findAll().stream().map(this::toResponse).toList();
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getGenre(),
            book.getImageUrl(),
            book.getDescription()
        );
    }
}
