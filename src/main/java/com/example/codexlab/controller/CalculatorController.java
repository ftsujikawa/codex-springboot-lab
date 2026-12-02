package com.example.codexlab.controller;

import com.example.codexlab.service.CalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 四則演算APIを提供するコントローラー。
 */
@RestController
@RequestMapping("/api/calculations")
public class CalculatorController {

	private final CalculatorService calculatorService;

	/**
	 * 計算サービスを注入してコントローラーを生成する。
	 *
	 * @param calculatorService 四則演算を実行するサービス
	 */
	public CalculatorController(CalculatorService calculatorService) {
		this.calculatorService = calculatorService;
	}

	/**
	 * 指定された演算を実行する。
	 *
	 * @param request 演算子と2つの整数を含むリクエスト
	 * @return 計算結果
	 */
	@PostMapping
	public CalculationResponse calculate(@RequestBody CalculationRequest request) {
		if (request == null || request.operation() == null || request.left() == null || request.right() == null) {
			throw new IllegalArgumentException("operation, left, and right are required");
		}

		int result = switch (request.operation()) {
			case "add" -> calculatorService.add(request.left(), request.right());
			case "subtract" -> calculatorService.subtract(request.left(), request.right());
			case "multiply" -> calculatorService.multiply(request.left(), request.right());
			case "divide" -> calculatorService.divide(request.left(), request.right());
			default -> throw new IllegalArgumentException("Unsupported operation: " + request.operation());
		};
		return new CalculationResponse(result);
	}

	/**
	 * 不正な計算リクエストをHTTP 400に変換する。
	 *
	 * @param exception 不正リクエストの原因
	 * @return エラーメッセージを含むレスポンス
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException exception) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(exception.getMessage()));
	}

	/**
	 * 計算リクエストを表すDTO。
	 *
	 * @param operation 演算子
	 * @param left 左辺の整数
	 * @param right 右辺の整数
	 */
	public record CalculationRequest(String operation, Integer left, Integer right) {
	}

	/**
	 * 計算結果を表すDTO。
	 *
	 * @param result 計算結果
	 */
	public record CalculationResponse(int result) {
	}

	/**
	 * APIエラーを表すDTO。
	 *
	 * @param message エラーメッセージ
	 */
	public record ErrorResponse(String message) {
	}
}
