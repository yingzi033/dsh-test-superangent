package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 计算历史接口的集成测试。
 */
@SpringBootTest
@AutoConfigureMockMvc
class HistoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CalcHistory history;

    @BeforeEach
    void clearHistory() {
        history.clear();
    }

    private void calculate(String op, int a, int b) throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"" + op + "\",\"a\":" + a + ",\"b\":" + b + "}"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("没有计算时历史为空")
    void historyIsEmptyInitially() throws Exception {
        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    @DisplayName("计算成功后应记录一条完整的历史")
    void successfulCalculationIsRecorded() throws Exception {
        calculate("add", 2, 3);

        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].op").value("add"))
                .andExpect(jsonPath("$[0].a").value(2))
                .andExpect(jsonPath("$[0].b").value(3))
                .andExpect(jsonPath("$[0].result").value(5))
                .andExpect(jsonPath("$[0].timestamp").isString());
    }

    @Test
    @DisplayName("计算失败不应记录历史")
    void failedCalculationIsNotRecorded() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"divide\",\"a\":1,\"b\":0}"))
                .andExpect(status().isBadRequest());

        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    @DisplayName("历史记录应按最新在前排序")
    void historyIsNewestFirst() throws Exception {
        calculate("add", 2, 3);
        calculate("multiply", 4, 5);

        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].op").value("multiply"))
                .andExpect(jsonPath("$[0].result").value(20))
                .andExpect(jsonPath("$[1].op").value("add"))
                .andExpect(jsonPath("$[1].result").value(5));
    }

    @Test
    @DisplayName("清空历史返回 204 并清空记录")
    void clearHistoryReturnsNoContent() throws Exception {
        calculate("add", 2, 3);

        mockMvc.perform(delete("/api/history"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    @DisplayName("接口最多返回最近 20 条记录")
    void historyReturnsOnlyLatestTwentyRecords() throws Exception {
        for (int i = 1; i <= 21; i++) {
            calculate("add", i, 0);
        }

        mockMvc.perform(get("/api/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20))
                .andExpect(jsonPath("$[0].a").value(21))
                .andExpect(jsonPath("$[19].a").value(2));
    }
}
