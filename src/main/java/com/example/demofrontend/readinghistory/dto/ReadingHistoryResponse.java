package com.example.demofrontend.readinghistory.dto;

import com.example.demofrontend.book.dto.BookResponse;
import com.example.demofrontend.readinghistory.domain.ReadingStatus;

public class ReadingHistoryResponse {

    private Long id;
    private Long userId;
    private BookResponse book;
    private ReadingStatus status;

    public ReadingHistoryResponse() {
    }

    public ReadingHistoryResponse(Long id, Long userId, BookResponse book, ReadingStatus status) {
        this.id = id;
        this.userId = userId;
        this.book = book;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BookResponse getBook() {
        return book;
    }

    public void setBook(BookResponse book) {
        this.book = book;
    }

    public ReadingStatus getStatus() {
        return status;
    }

    public void setStatus(ReadingStatus status) {
        this.status = status;
    }
}
