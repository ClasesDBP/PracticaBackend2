package com.example.demofrontend.readinghistory.dto;

import com.example.demofrontend.readinghistory.domain.ReadingStatus;
import jakarta.validation.constraints.NotNull;

public class HistoryRequest {

    @NotNull(message = "El userId es obligatorio")
    private Long userId;

    @NotNull(message = "El bookId es obligatorio")
    private Long bookId;

    @NotNull(message = "El status es obligatorio")
    private ReadingStatus status;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public ReadingStatus getStatus() {
        return status;
    }

    public void setStatus(ReadingStatus status) {
        this.status = status;
    }
}
