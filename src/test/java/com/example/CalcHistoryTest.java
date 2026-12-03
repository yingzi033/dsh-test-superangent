package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalcHistoryTest {

    private final CalcHistory history = new CalcHistory();

    private CalcRecord record(int result) {
        return new CalcRecord("add", result, 0, result,
                Instant.parse("2026-12-03T00:00:00Z"));
    }

    @Test
    @DisplayName("空历史应返回空列表")
    void emptyHistoryReturnsEmptyList() {
        assertTrue(history.recent().isEmpty());
    }

    @Test
    @DisplayName("最近的历史记录应排在最前")
    void recentReturnsNewestFirst() {
        history.add(record(1));
        history.add(record(2));

        List<Integer> results = history.recent().stream()
                .map(CalcRecord::result)
                .toList();

        assertEquals(List.of(2, 1), results);
    }

    @Test
    @DisplayName("环形缓冲最多保留 20 条记录并覆盖最旧记录")
    void keepsOnlyLatestTwentyRecords() {
        for (int i = 1; i <= 25; i++) {
            history.add(record(i));
        }

        List<CalcRecord> recent = history.recent();

        assertEquals(20, recent.size());
        assertEquals(25, recent.get(0).result());
        assertEquals(6, recent.get(19).result());
    }

    @Test
    @DisplayName("清空后历史为空且可继续记录")
    void clearRemovesAllRecords() {
        history.add(record(1));

        history.clear();
        assertTrue(history.recent().isEmpty());

        history.add(record(2));
        assertEquals(1, history.recent().size());
        assertEquals(2, history.recent().get(0).result());
    }
}
