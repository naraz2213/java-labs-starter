package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeanCenteringNormalizationTest {

    @Test
    void centersValuesAroundZero() {
        NormalizationStrategy strategy = new MeanCenteringNormalization();
        double[] input = {2.0, 4.0, 6.0}; // Среднее = 4.0

        double[] result = strategy.normalize(input);

        // 2 - 4 = -2; 4 - 4 = 0; 6 - 4 = 2
        assertArrayEquals(new double[]{-2.0, 0.0, 2.0}, result, 1e-9);
    }

    @Test
    void doesNotModifyInputArray() {
        NormalizationStrategy strategy = new MeanCenteringNormalization();
        double[] input = {10.0, 20.0};
        double[] original = {10.0, 20.0};

        strategy.normalize(input);

        assertArrayEquals(original, input, 1e-9);
    }
}