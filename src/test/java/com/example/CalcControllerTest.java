package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 计算接口的集成测试：覆盖成功路径与各类参数错误。
 */
@SpringBootTest
@AutoConfigureMockMvc
class CalcControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("两个正数相加应返回 5")
    void addReturnsSum() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"add\",\"a\":2,\"b\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.op").value("add"))
                .andExpect(jsonPath("$.result").value(5));
    }

    @Test
    @DisplayName("两个正数相减应返回 2")
    void subtractReturnsDifference() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"subtract\",\"a\":5,\"b\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.op").value("subtract"))
                .andExpect(jsonPath("$.result").value(2));
    }

    @Test
    @DisplayName("负数参与相加应返回 1")
    void addHandlesNegativeOperand() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"add\",\"a\":-2,\"b\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(1));
    }

    @Test
    @DisplayName("两个正数相乘应返回 12")
    void multiplyReturnsProduct() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"multiply\",\"a\":3,\"b\":4}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.op").value("multiply"))
                .andExpect(jsonPath("$.result").value(12));
    }

    @Test
    @DisplayName("两个正数相除应返回 3")
    void divideReturnsQuotient() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"divide\",\"a\":6,\"b\":2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.op").value("divide"))
                .andExpect(jsonPath("$.result").value(3));
    }

    @Test
    @DisplayName("除数为 0 应返回 400 且错误码为 division_by_zero")
    void divideByZeroReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"divide\",\"a\":1,\"b\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("division_by_zero"));
    }

    @Test
    @DisplayName("未支持的操作应返回 400 且错误码为 unknown_operator")
    void unknownOperatorReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"modulo\",\"a\":5,\"b\":3}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("unknown_operator"));
    }

    @Test
    @DisplayName("缺少操作符应返回 400 且错误码为 missing_operator")
    void missingOperatorReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"a\":2,\"b\":3}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("missing_operator"));
    }

    @Test
    @DisplayName("缺少第二个操作数应返回 400 且错误码为 missing_operand")
    void missingOperandReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/calc")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"op\":\"add\",\"a\":2}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("missing_operand"));
    }
}
