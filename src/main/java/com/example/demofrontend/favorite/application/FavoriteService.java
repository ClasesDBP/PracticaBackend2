package com.example.demofrontend.favorite.application;

import com.example.demofrontend.book.application.BookService;
import com.example.demofrontend.book.domain.Book;
import com.example.demofrontend.book.dto.BookResponse;
import com.example.demofrontend.book.repository.BookRepository;
import com.example.demofrontend.favorite.domain.Favorite;
import com.example.demofrontend.favorite.dto.FavoriteRequest;
import com.example.demofrontend.favorite.repository.FavoriteRepository;
import com.example.demofrontend.user.domain.User;
import com.example.demofrontend.user.repository.UserRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BookService bookService;

    public FavoriteService(
        FavoriteRepository favoriteRepository,
        UserRepository userRepository,
        BookRepository bookRepository,
        BookService bookService
    ) {
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.bookService = bookService;
    }

    public List<BookResponse> getFavorites(Long userId) {
        User user = getUser(userId);
        return favoriteRepository.findByUserId(user.getId()).stream()
            .map(Favorite::getBook)
            .map(bookService::toResponse)
            .toList();
    }

    @Transactional
    public BookResponse addFavorite(FavoriteRequest request) {
        User user = getUser(request.getUserId());
        Book book = getBook(request.getBookId());

        if (favoriteRepository.findByUserIdAndBookId(user.getId(), book.getId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El libro ya esta en favoritos");
        }

        favoriteRepository.save(new Favorite(user, book));
        return bookService.toResponse(book);
    }

    @Transactional
    public void deleteFavorite(FavoriteRequest request) {
        getUser(request.getUserId());
        getBook(request.getBookId());

        Favorite favorite = favoriteRepository.findByUserIdAndBookId(request.getUserId(), request.getBookId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Favorito no encontrado"));

        favoriteRepository.delete(favorite);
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
