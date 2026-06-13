package com.example.demofrontend.readinghistory.application;

import com.example.demofrontend.config.ApiMessageResponse;
import com.example.demofrontend.readinghistory.dto.HistoryDeleteRequest;
import com.example.demofrontend.readinghistory.dto.HistoryRequest;
import com.example.demofrontend.readinghistory.dto.ReadingHistoryResponse;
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
@RequestMapping("/api/user/history")
public class ReadingHistoryController {

    private final ReadingHistoryService readingHistoryService;

    public ReadingHistoryController(ReadingHistoryService readingHistoryService) {
        this.readingHistoryService = readingHistoryService;
    }

    @GetMapping("/{userId}")
    public List<ReadingHistoryResponse> getHistory(@PathVariable Long userId) {
        return readingHistoryService.getHistory(userId);
    }

    @PostMapping
    public ReadingHistoryResponse upsertHistory(@Valid @RequestBody HistoryRequest request) {
        return readingHistoryService.upsertHistory(request);
    }

    @DeleteMapping
    public ApiMessageResponse deleteHistory(@Valid @RequestBody HistoryDeleteRequest request) {
        readingHistoryService.deleteHistory(request);
        return new ApiMessageResponse("Historial eliminado correctamente");
    }
}
