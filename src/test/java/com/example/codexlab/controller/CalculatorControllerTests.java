package com.example.codexlab.controller;

import com.example.codexlab.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.hamcrest.Matchers.containsString;

/**
 * {@link CalculatorController} のWeb APIテスト。
 */
@WebMvcTest(CalculatorController.class)
@Import(CalculatorService.class)
class CalculatorControllerTests {

	@Autowired
	private MockMvc mockMvc;

	/**
	 * 加算リクエストが計算結果を返すことを検証する。
	 *
	 * @throws Exception MockMvc実行時の例外
	 */
	@Test
	void calculatesAddition() throws Exception {
		mockMvc.perform(post("/api/calculations")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"operation\":\"add\",\"left\":3,\"right\":4}"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.result").value(7));
	}

	/**
	 * 除数が0の場合にHTTP 400を返すことを検証する。
	 *
	 * @throws Exception MockMvc実行時の例外
	 */
	@Test
	void rejectsDivisionByZero() throws Exception {
		mockMvc.perform(post("/api/calculations")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"operation\":\"divide\",\"left\":10,\"right\":0}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.message").value("Divisor must not be zero"));
	}

	/**
	 * 未対応の演算子を拒否することを検証する。
	 *
	 * @throws Exception MockMvc実行時の例外
	 */
	@Test
	void rejectsUnsupportedOperation() throws Exception {
		mockMvc.perform(post("/api/calculations")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"operation\":\"power\",\"left\":2,\"right\":3}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.message").value(containsString("Unsupported operation")));
	}

	/**
	 * 必須項目が欠落したリクエストを拒否することを検証する。
	 *
	 * @throws Exception MockMvc実行時の例外
	 */
	@Test
	void rejectsRequestWithMissingValue() throws Exception {
		mockMvc.perform(post("/api/calculations")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"operation\":\"add\",\"left\":3}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.message").value("operation, left, and right are required"));
	}
}
