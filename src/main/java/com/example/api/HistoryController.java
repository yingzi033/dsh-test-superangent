package com.example.api;

import com.example.CalcHistory;
import com.example.CalcRecord;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 计算历史接口。
 *
 * <p>{@code GET /api/history} 返回最近的计算记录，{@code DELETE /api/history}
 * 清空历史并返回 204。
 */
@RestController
@RequestMapping("/api")
public class HistoryController {

    private final CalcHistory history;

    public HistoryController(CalcHistory history) {
        this.history = history;
    }

    @GetMapping("/history")
    public List<CalcRecord> history() {
        return history.recent();
    }

    @DeleteMapping("/history")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clear() {
        history.clear();
    }
}
