package com.example.demofrontend.book.repository;

import com.example.demofrontend.book.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
