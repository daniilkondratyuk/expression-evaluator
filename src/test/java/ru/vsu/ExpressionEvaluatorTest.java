package ru.vsu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpressionEvaluatorTest {

    private ExpressionEvaluator evaluator;

    @BeforeEach
    public void setUp() {
        evaluator = new ExpressionEvaluator();
    }

    @Test
    public void testSimpleExpression() throws Exception {
        assertEquals(7.0, evaluator.evaluate("3 + 4", null));
    }

    @Test
    public void testComplexExpression() throws Exception {
        assertEquals(10.0, evaluator.evaluate("(2 + 3) * 2", null));
    }

    @Test
    public void testInvalidExpression() {
        assertThrows(IllegalArgumentException.class, () -> {
            evaluator.evaluate("3 +", null);
        });
    }
}