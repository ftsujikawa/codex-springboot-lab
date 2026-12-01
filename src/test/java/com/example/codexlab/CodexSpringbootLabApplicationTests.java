package com.example.codexlab;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.example.codexlab.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * {@link CodexSpringbootLabApplication} の起動を検証するテスト。
 *
 * <p>{@code main} メソッド経由でアプリケーションコンテキストを起動する。
 */
@SpringBootTest(useMainMethod = SpringBootTest.UseMainMethod.ALWAYS)
class CodexSpringbootLabApplicationTests {

	/**
	 * {@code main} 経由で起動したコンテキストに {@link CalculatorService} が登録されていることを検証する。
	 *
	 * @param calculatorService コンテキストから注入されるサービス
	 */
	@Test
	void mainStartsContextWithCalculatorService(@Autowired CalculatorService calculatorService) {
		assertNotNull(calculatorService);
	}

}
