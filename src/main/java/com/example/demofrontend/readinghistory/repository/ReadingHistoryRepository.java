package com.example.demofrontend.readinghistory.repository;

import com.example.demofrontend.readinghistory.domain.ReadingHistory;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadingHistoryRepository extends JpaRepository<ReadingHistory, Long> {

    List<ReadingHistory> findByUserId(Long userId);

    Optional<ReadingHistory> findByUserIdAndBookId(Long userId, Long bookId);
}
