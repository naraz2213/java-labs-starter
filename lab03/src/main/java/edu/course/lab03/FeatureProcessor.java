package edu.course.lab03;

public class FeatureProcessor {

    // 1. Храним поле интерфейсного типа (по условию)
    private final NormalizationStrategy strategy;

    // 2. Получаем стратегию через конструктор (не создаем внутри!)
    public FeatureProcessor(NormalizationStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy must not be null");
        }
        this.strategy = strategy;
    }

    // 3. Делегируем работу стратегии
    public double[] process(double[] values) {
        return strategy.normalize(values);
    }
}