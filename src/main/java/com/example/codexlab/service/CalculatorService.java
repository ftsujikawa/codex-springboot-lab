package com.example.codexlab.service;

import org.springframework.stereotype.Service;

/**
 * 整数の四則演算を提供するサービス。
 *
 * <p>結果が {@code int} の範囲を超える場合、例外は送出せず Java の {@code int} 演算規則に従って
 * 値が回り込む（オーバーフローする）。
 */
@Service
public class CalculatorService {

	/**
	 * 2つの整数を加算する。
	 *
	 * @param a 被加数
	 * @param b 加数
	 * @return {@code a + b}（オーバーフロー時は回り込んだ値）
	 */
	public int add(int a, int b) {
		return a + b;
	}

	/**
	 * 2つの整数を減算する。
	 *
	 * @param a 被減数
	 * @param b 減数
	 * @return {@code a - b}（オーバーフロー時は回り込んだ値）
	 */
	public int subtract(int a, int b) {
		return a - b;
	}

	/**
	 * 2つの整数を乗算する。
	 *
	 * @param a 被乗数
	 * @param b 乗数
	 * @return {@code a * b}（オーバーフロー時は回り込んだ値）
	 */
	public int multiply(int a, int b) {
		return a * b;
	}

	/**
	 * 2つの整数を除算する。商は 0 方向に切り捨てられる。
	 *
	 * <p>{@code Integer.MIN_VALUE / -1} はオーバーフローし {@code Integer.MIN_VALUE} を返す。
	 *
	 * @param a 被除数
	 * @param b 除数
	 * @return {@code a / b} の商
	 * @throws IllegalArgumentException {@code b} が 0 の場合
	 */
	public int divide(int a, int b) {
		if (b == 0) {
			throw new IllegalArgumentException("Divisor must not be zero");
		}
		return a / b;
	}
}
