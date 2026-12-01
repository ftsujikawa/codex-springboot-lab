package com.example.codexlab.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link CalculatorService} の単体テスト。
 *
 * <p>Spring コンテキストは起動せず、サービスを直接生成して検証する。
 */
class CalculatorServiceTests {

	private final CalculatorService calculator = new CalculatorService();

	/**
	 * 正・負・0 を含む通常の加算結果を検証する。
	 */
	@Test
	void addsIntegers() {
		assertEquals(7, calculator.add(3, 4));
		assertEquals(1, calculator.add(-3, 4));
		assertEquals(4, calculator.add(4, 0));
	}

	/**
	 * 0 同士、および 0 と負の整数の加算結果を検証する。
	 */
	@Test
	void addsZeroToZeroAndToANegativeInteger() {
		int negative = -4;

		int zeroSum = calculator.add(0, 0);
		int negativeSum = calculator.add(0, negative);

		assertEquals(0, zeroSum);
		assertEquals(negative, negativeSum);
	}

	/**
	 * 結果がちょうど {@code int} の上限・下限になる加算を検証する。
	 */
	@Test
	void addsIntegersAtTheLimitsOfIntRange() {
		int upperNeighbor = Integer.MAX_VALUE - 1;
		int lowerNeighbor = Integer.MIN_VALUE + 1;

		int upperResult = calculator.add(upperNeighbor, 1);
		int lowerResult = calculator.add(lowerNeighbor, -1);

		assertEquals(Integer.MAX_VALUE, upperResult);
		assertEquals(Integer.MIN_VALUE, lowerResult);
	}

	/**
	 * 加算がオーバーフローすると反対側の限界値に回り込むことを検証する。
	 */
	@Test
	void wrapsToOppositeLimitWhenAdditionOverflows() {
		int maximum = Integer.MAX_VALUE;
		int minimum = Integer.MIN_VALUE;

		int aboveMaximum = calculator.add(maximum, 1);
		int belowMinimum = calculator.add(minimum, -1);

		assertEquals(minimum, aboveMaximum);
		assertEquals(maximum, belowMinimum);
	}

	/**
	 * {@code Integer.MIN_VALUE} 同士の加算が 0 に回り込むことを検証する。
	 */
	@Test
	void wrapsToZeroWhenAddingTwoMinimumInts() {
		int result = calculator.add(Integer.MIN_VALUE, Integer.MIN_VALUE);

		assertEquals(0, result);
	}

	/**
	 * 正・負・0 を含む通常の減算結果を検証する。
	 */
	@Test
	void subtractsIntegers() {
		assertEquals(-1, calculator.subtract(3, 4));
		assertEquals(7, calculator.subtract(3, -4));
		assertEquals(-7, calculator.subtract(-3, 4));
		assertEquals(4, calculator.subtract(4, 0));
		assertEquals(0, calculator.subtract(5, 5));
	}

	/**
	 * 結果がちょうど {@code int} の上限・下限になる減算を検証する。
	 */
	@Test
	void subtractsIntegersAtTheLimitsOfIntRange() {
		int upperResult = calculator.subtract(Integer.MAX_VALUE - 1, -1);
		int lowerResult = calculator.subtract(Integer.MIN_VALUE + 1, 1);

		assertEquals(Integer.MAX_VALUE, upperResult);
		assertEquals(Integer.MIN_VALUE, lowerResult);
	}

	/**
	 * 減算がオーバーフローすると反対側の限界値に回り込むことを検証する。
	 */
	@Test
	void wrapsToOppositeLimitWhenSubtractionOverflows() {
		int belowMinimum = calculator.subtract(Integer.MIN_VALUE, 1);
		int aboveMaximum = calculator.subtract(Integer.MAX_VALUE, -1);

		assertEquals(Integer.MAX_VALUE, belowMinimum);
		assertEquals(Integer.MIN_VALUE, aboveMaximum);
	}

	/**
	 * 0 から {@code Integer.MIN_VALUE} を引くと {@code Integer.MIN_VALUE} に回り込むことを検証する。
	 */
	@Test
	void wrapsWhenSubtractingMinimumIntFromZero() {
		int result = calculator.subtract(0, Integer.MIN_VALUE);

		assertEquals(Integer.MIN_VALUE, result);
	}

	/**
	 * 符号の組み合わせを含む通常の乗算結果を検証する。
	 */
	@Test
	void multipliesIntegers() {
		assertEquals(12, calculator.multiply(3, 4));
		assertEquals(-12, calculator.multiply(-3, 4));
		assertEquals(12, calculator.multiply(-3, -4));
		assertEquals(4, calculator.multiply(4, 1));
	}

	/**
	 * 限界値に 0 を掛けると 0 になることを検証する。
	 */
	@Test
	void returnsZeroWhenMultiplyingByZero() {
		int positiveResult = calculator.multiply(Integer.MAX_VALUE, 0);
		int negativeResult = calculator.multiply(0, Integer.MIN_VALUE);

		assertEquals(0, positiveResult);
		assertEquals(0, negativeResult);
	}

	/**
	 * 限界値に 1 や -1 を掛けてもオーバーフローしないことを検証する。
	 */
	@Test
	void multipliesAtTheLimitsOfIntRangeWithoutOverflow() {
		int maximumResult = calculator.multiply(Integer.MAX_VALUE, 1);
		int negatedMaximumResult = calculator.multiply(Integer.MAX_VALUE, -1);
		int minimumResult = calculator.multiply(Integer.MIN_VALUE, 1);

		assertEquals(Integer.MAX_VALUE, maximumResult);
		assertEquals(-Integer.MAX_VALUE, negatedMaximumResult);
		assertEquals(Integer.MIN_VALUE, minimumResult);
	}

	/**
	 * 乗算がオーバーフローすると回り込んだ値になることを検証する。
	 */
	@Test
	void wrapsWhenMultiplicationOverflows() {
		int doubledMaximum = calculator.multiply(Integer.MAX_VALUE, 2);
		int negatedMinimum = calculator.multiply(Integer.MIN_VALUE, -1);
		int squaredLarge = calculator.multiply(65536, 65536);

		assertEquals(-2, doubledMaximum);
		assertEquals(Integer.MIN_VALUE, negatedMinimum);
		assertEquals(0, squaredLarge);
	}

	/**
	 * 正・負・0 を含む通常の除算結果（0 方向への切り捨て）を検証する。
	 */
	@Test
	void dividesIntegers() {
		assertEquals(3, calculator.divide(12, 4));
		assertEquals(2, calculator.divide(7, 3));
		assertEquals(-2, calculator.divide(-7, 3));
		assertEquals(0, calculator.divide(0, 3));
	}

	/**
	 * 0 に隣接する除数 1 と -1 による除算を検証する。
	 */
	@Test
	void dividesByTheNonzeroNeighborsOfZero() {
		int dividend = Integer.MAX_VALUE;

		int positiveDivisorResult = calculator.divide(dividend, 1);
		int negativeDivisorResult = calculator.divide(dividend, -1);

		assertEquals(dividend, positiveDivisorResult);
		assertEquals(-dividend, negativeDivisorResult);
	}

	/**
	 * 除数が負の場合も商が 0 方向に切り捨てられることを検証する。
	 */
	@Test
	void truncatesTowardZeroWithNegativeDivisor() {
		int divisor = -3;

		int negativeQuotient = calculator.divide(7, divisor);
		int positiveQuotient = calculator.divide(-7, divisor);

		assertEquals(-2, negativeQuotient);
		assertEquals(2, positiveQuotient);
	}

	/**
	 * 被除数の絶対値が除数より小さい場合に商が 0 になることを検証する。
	 */
	@Test
	void returnsZeroWhenDividendMagnitudeIsSmallerThanDivisorMagnitude() {
		int divisor = 3;

		int positiveDividendResult = calculator.divide(2, divisor);
		int negativeDividendResult = calculator.divide(-2, divisor);

		assertEquals(0, positiveDividendResult);
		assertEquals(0, negativeDividendResult);
	}

	/**
	 * {@code Integer.MIN_VALUE / -1} がオーバーフローして {@code Integer.MIN_VALUE} を返すことを検証する。
	 */
	@Test
	void returnsMinimumIntWhenDivisionOverflows() {
		int dividend = Integer.MIN_VALUE;
		int divisor = -1;

		int quotient = calculator.divide(dividend, divisor);

		assertEquals(Integer.MIN_VALUE, quotient);
	}

	/**
	 * {@code Integer.MIN_VALUE / 1} がオーバーフローしないことを検証する。
	 */
	@Test
	void dividesMinimumIntByOneWithoutOverflow() {
		int quotient = calculator.divide(Integer.MIN_VALUE, 1);

		assertEquals(Integer.MIN_VALUE, quotient);
	}

	/**
	 * {@code (Integer.MIN_VALUE + 1) / -1} が {@code Integer.MAX_VALUE} になることを検証する。
	 */
	@Test
	void dividesNextIntAboveMinimumByNegativeOneWithoutOverflow() {
		int dividend = Integer.MIN_VALUE + 1;

		int quotient = calculator.divide(dividend, -1);

		assertEquals(Integer.MAX_VALUE, quotient);
	}

	/**
	 * 除数が {@code Integer.MIN_VALUE} の場合の絶対値境界での商を検証する。
	 */
	@Test
	void dividesByMinimumIntAtTheMagnitudeBoundary() {
		int divisor = Integer.MIN_VALUE;

		int equalDividendQuotient = calculator.divide(Integer.MIN_VALUE, divisor);
		int smallerMagnitudeQuotient = calculator.divide(Integer.MIN_VALUE + 1, divisor);

		assertEquals(1, equalDividendQuotient);
		assertEquals(0, smallerMagnitudeQuotient);
	}

	/**
	 * 除数が {@code Integer.MAX_VALUE} の場合の絶対値境界での商を検証する。
	 */
	@Test
	void dividesByMaximumIntAtTheMagnitudeBoundary() {
		int divisor = Integer.MAX_VALUE;

		int equalDividendQuotient = calculator.divide(Integer.MAX_VALUE, divisor);
		int smallerDividendQuotient = calculator.divide(Integer.MAX_VALUE - 1, divisor);
		int minimumDividendQuotient = calculator.divide(Integer.MIN_VALUE, divisor);

		assertEquals(1, equalDividendQuotient);
		assertEquals(0, smallerDividendQuotient);
		assertEquals(-1, minimumDividendQuotient);
	}

	/**
	 * 除数が 0 の場合に {@link IllegalArgumentException} が送出されることを検証する。
	 */
	@Test
	void rejectsZeroDivisor() {
		assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
	}

	/**
	 * 被除数・除数がともに 0 の場合も {@link IllegalArgumentException} が送出されることを検証する。
	 */
	@Test
	void rejectsZeroDivisorWhenDividendIsAlsoZero() {
		int dividend = 0;
		int divisor = 0;

		assertThrows(IllegalArgumentException.class, () -> calculator.divide(dividend, divisor));
	}

	/**
	 * 負の被除数を 0 で割る場合も {@link IllegalArgumentException} が送出されることを検証する。
	 */
	@Test
	void rejectsZeroDivisorForNegativeDividend() {
		int dividend = Integer.MIN_VALUE;
		int divisor = 0;

		assertThrows(IllegalArgumentException.class, () -> calculator.divide(dividend, divisor));
	}
}
