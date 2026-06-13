package com.example.demofrontend.favorite.application;

import com.example.demofrontend.book.dto.BookResponse;
import com.example.demofrontend.config.ApiMessageResponse;
import com.example.demofrontend.favorite.dto.FavoriteRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @GetMapping("/{userId}")
    public List<BookResponse> getFavorites(@PathVariable Long userId) {
        return favoriteService.getFavorites(userId);
    }

    @PostMapping
    public BookResponse addFavorite(@Valid @RequestBody FavoriteRequest request) {
        return favoriteService.addFavorite(request);
    }

    @DeleteMapping
    public ApiMessageResponse deleteFavorite(@Valid @RequestBody FavoriteRequest request) {
        favoriteService.deleteFavorite(request);
        return new ApiMessageResponse("Favorito eliminado correctamente");
    }
}
