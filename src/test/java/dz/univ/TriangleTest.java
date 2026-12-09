package dz.univ;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TriangleTest {

    private final Triangle triangle = new Triangle();

    @Test
    void shouldReturnEquilateralForThreeEqualSides() {
        assertEquals("EQUILATERAL", triangle.classify(5, 5, 5));
    }

    @Test
    void shouldReturnIsoscelesForTwoEqualSides() {
        assertEquals("ISOSCELES", triangle.classify(5, 5, 3));
    }

    @Test
    void shouldReturnIsoscelesWhenLastTwoSidesAreEqual() {
        assertEquals("ISOSCELES", triangle.classify(3, 5, 5));
    }

    @Test
    void shouldReturnScaleneForThreeDifferentSides() {
        assertEquals("SCALENE", triangle.classify(4, 5, 6));
    }

    @Test
    void shouldReturnIsoscelesWhenFirstAndLastSidesAreEqual() {
        assertEquals("ISOSCELES", triangle.classify(5, 3, 5));
    }

    @Test
    void shouldReturnInvalidWhenOneSideIsZero() {
        assertEquals("INVALID", triangle.classify(0, 4, 5));
    }

    @Test
    void shouldReturnInvalidWhenOneSideIsNegative() {
        assertEquals("INVALID", triangle.classify(3, -4, 5));
    }

    @Test
    void shouldReturnInvalidWhenAllSidesAreZero() {
        assertEquals("INVALID", triangle.classify(0, 0, 0));
    }

    @Test
    void shouldReturnNotATriangleWhenOneSideIsTooLong() {
        assertEquals("NOT_A_TRIANGLE", triangle.classify(1, 2, 10));
    }

    @Test
    void shouldReturnNotATriangleWhenSumEqualsThirdSide() {
        assertEquals("NOT_A_TRIANGLE", triangle.classify(2, 3, 5));
    }

    @Test
    void shouldReturnNotATriangleBeforeCheckingCategory() {
        assertEquals("NOT_A_TRIANGLE", triangle.classify(1, 1, 10));
    }

    @Test
    void shouldReturnEquilateralForMaxIntSidesWithoutOverflow() {
        assertEquals("EQUILATERAL",
                triangle.classify(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
    }
}
