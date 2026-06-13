package com.example.demofrontend.config;

import com.example.demofrontend.book.domain.Book;
import com.example.demofrontend.book.repository.BookRepository;
import com.example.demofrontend.favorite.domain.Favorite;
import com.example.demofrontend.favorite.repository.FavoriteRepository;
import com.example.demofrontend.readinghistory.domain.ReadingHistory;
import com.example.demofrontend.readinghistory.domain.ReadingStatus;
import com.example.demofrontend.readinghistory.repository.ReadingHistoryRepository;
import com.example.demofrontend.user.domain.User;
import com.example.demofrontend.user.repository.UserRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(
        UserRepository userRepository,
        BookRepository bookRepository,
        FavoriteRepository favoriteRepository,
        ReadingHistoryRepository readingHistoryRepository,
        PasswordEncoder passwordEncoder
    ) {
        return args -> {
            migratePlainTextPasswords(userRepository, passwordEncoder);

            if (bookRepository.count() > 0) {
                return;
            }

            User danna = userRepository.findByEmail("danna@test.com")
                .orElseGet(() -> userRepository.save(new User(
                    "Danna",
                    "danna@test.com",
                    passwordEncoder.encode("123456")
                )));

            User alex = userRepository.findByEmail("alex@test.com")
                .orElseGet(() -> userRepository.save(new User(
                    "Alex",
                    "alex@test.com",
                    passwordEncoder.encode("123456")
                )));

            List<Book> books = bookRepository.saveAll(List.of(
                new Book("Cien anos de soledad", "Gabriel Garcia Marquez", "Realismo magico", "https://images.unsplash.com/photo-1512820790803-83ca734da794", "La historia de la familia Buendia a traves de generaciones en Macondo."),
                new Book("1984", "George Orwell", "Distopia", "https://images.unsplash.com/photo-1544947950-fa07a98d237f", "Una novela sobre vigilancia, control y resistencia en un estado totalitario."),
                new Book("Orgullo y prejuicio", "Jane Austen", "Romance", "https://images.unsplash.com/photo-1516979187457-637abb4f9353", "Relaciones, clase social y orgullo en la Inglaterra del siglo XIX."),
                new Book("El principito", "Antoine de Saint-Exupery", "Fabula", "https://images.unsplash.com/photo-1519682337058-a94d519337bc", "Un viaje poetico sobre amistad, perdida e imaginacion."),
                new Book("Don Quijote de la Mancha", "Miguel de Cervantes", "Clasico", "https://images.unsplash.com/photo-1511108690759-009324a90311", "La aventura del caballero idealista y su fiel escudero Sancho."),
                new Book("Fahrenheit 451", "Ray Bradbury", "Ciencia ficcion", "https://images.unsplash.com/photo-1495446815901-a7297e633e8d", "Bomberos queman libros en una sociedad que teme al pensamiento critico."),
                new Book("Matar a un ruisenor", "Harper Lee", "Drama", "https://images.unsplash.com/photo-1506880018603-83d5b814b5a6", "Una historia sobre justicia, prejuicio y crecimiento en el sur de Estados Unidos."),
                new Book("La sombra del viento", "Carlos Ruiz Zafon", "Misterio", "https://images.unsplash.com/photo-1526243741027-444d633d7365", "Un joven descubre un libro olvidado que cambia su vida para siempre."),
                new Book("Harry Potter y la piedra filosofal", "J. K. Rowling", "Fantasia", "https://images.unsplash.com/photo-1516972810927-80185027ca84", "El inicio de la vida magica de Harry en Hogwarts."),
                new Book("Los juegos del hambre", "Suzanne Collins", "Distopia", "https://images.unsplash.com/photo-1474932430478-367dbb6832c1", "Katniss lucha por sobrevivir y desafiar al Capitolio."),
                new Book("Sapiens", "Yuval Noah Harari", "Historia", "https://images.unsplash.com/photo-1491841550275-ad7854e35ca6", "Un recorrido accesible por la historia de la humanidad."),
                new Book("Atomic Habits", "James Clear", "Desarrollo personal", "https://images.unsplash.com/photo-1516972810927-80185027ca84", "Como pequenos habitos generan cambios sostenibles en el tiempo."),
                new Book("El nombre del viento", "Patrick Rothfuss", "Fantasia", "https://images.unsplash.com/photo-1512820790803-83ca734da794", "Kvothe narra su leyenda entre musica, magia y tragedia."),
                new Book("Dune", "Frank Herbert", "Ciencia ficcion", "https://images.unsplash.com/photo-1507842217343-583bb7270b66", "Politica, religion y poder en el desierto de Arrakis."),
                new Book("La chica del tren", "Paula Hawkins", "Thriller", "https://images.unsplash.com/photo-1496104679561-38b4367788d5", "Una mujer observa una vida ajena que termina conectandola con un crimen."),
                new Book("Reina Roja", "Juan Gomez-Jurado", "Suspenso", "https://images.unsplash.com/photo-1495640388908-05fa85288e61", "Una investigadora brillante vuelve para resolver un caso imposible."),
                new Book("El alquimista", "Paulo Coelho", "Aventura", "https://images.unsplash.com/photo-1512820790803-83ca734da794", "La busqueda personal de un pastor por su leyenda personal."),
                new Book("La biblioteca de la medianoche", "Matt Haig", "Ficcion contemporanea", "https://images.unsplash.com/photo-1519682577862-22b62b24e493", "Una mujer explora vidas alternativas entre arrepentimientos y esperanza."),
                new Book("Ready Player One", "Ernest Cline", "Ciencia ficcion", "https://images.unsplash.com/photo-1481627834876-b7833e8f5570", "Una caceria virtual redefine el futuro del mundo digital."),
                new Book("Percy Jackson y el ladron del rayo", "Rick Riordan", "Fantasia juvenil", "https://images.unsplash.com/photo-1511108690759-009324a90311", "Mitologia griega y aventura moderna en una historia de descubrimiento.")
            ));

            favoriteRepository.saveAll(List.of(
                new Favorite(danna, books.get(1)),
                new Favorite(danna, books.get(3)),
                new Favorite(alex, books.get(0))
            ));

            readingHistoryRepository.saveAll(List.of(
                new ReadingHistory(danna, books.get(2), ReadingStatus.LEYENDO),
                new ReadingHistory(danna, books.get(5), ReadingStatus.TERMINADO),
                new ReadingHistory(alex, books.get(4), ReadingStatus.LEYENDO)
            ));
        };
    }

    private void migratePlainTextPasswords(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        List<User> usersToUpdate = userRepository.findAll().stream()
            .filter(user -> !isBcryptHash(user.getPassword()))
            .peek(user -> user.setPassword(passwordEncoder.encode(user.getPassword())))
            .toList();

        if (!usersToUpdate.isEmpty()) {
            userRepository.saveAll(usersToUpdate);
        }
    }

    private boolean isBcryptHash(String password) {
        return password != null
            && (password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$"));
    }
}
