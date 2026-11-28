package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeatureProcessorTest {

    @Test
    void processorSupportsStrategyReplacement() {
        double[] input = {10.0, 20.0, 30.0};

        // 1. Работаем с MinMaxNormalization
        FeatureProcessor minMaxProcessor = new FeatureProcessor(new MinMaxNormalization());
        double[] minMaxResult = minMaxProcessor.process(input);
        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, minMaxResult, 1e-9);

        // 2. Меняем стратегию на MeanCentering (сам класс FeatureProcessor мы НЕ меняем!)
        FeatureProcessor meanProcessor = new FeatureProcessor(new MeanCenteringNormalization());
        double[] meanResult = meanProcessor.process(input);
        assertArrayEquals(new double[]{-10.0, 0.0, 10.0}, meanResult, 1e-9);
    }

    @Test
    void processorRejectsNullStrategy() {
        assertThrows(IllegalArgumentException.class, () -> new FeatureProcessor(null));
    }
}