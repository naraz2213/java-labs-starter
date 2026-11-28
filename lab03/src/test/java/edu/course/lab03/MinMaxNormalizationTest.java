package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MinMaxNormalizationTest {

    @Test
    void normalizesSimpleArray() {
        NormalizationStrategy strategy = new MinMaxNormalization();
        double[] input = {10.0, 20.0, 30.0};

        double[] result = strategy.normalize(input);

        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-9);
    }

    @Test
    void handlesAllSameValuesWithoutDivisionByZero() {
        NormalizationStrategy strategy = new MinMaxNormalization();
        double[] input = {5.0, 5.0, 5.0};

        double[] result = strategy.normalize(input);

        // Если все числа равны, max - min = 0.
        // Ожидаем массив из нулей, чтобы избежать NaN.
        assertArrayEquals(new double[]{0.0, 0.0, 0.0}, result, 1e-9);
    }

    @Test
    void doesNotModifyInputArray() {
        NormalizationStrategy strategy = new MinMaxNormalization();
        double[] input = {1.0, 2.0, 3.0};
        double[] original = {1.0, 2.0, 3.0};

        strategy.normalize(input);

        // Проверяем, что исходный массив остался прежним
        assertArrayEquals(original, input, 1e-9);
    }
}