package edu.course.lab03;

public class MeanCenteringNormalization implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        if (values == null || values.length == 0) {
            return new double[0];
        }

        // 1. Считаем среднее значение (mean)
        double sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        double mean = sum / values.length;

        // 2. Создаем новый массив для результата
        double[] result = new double[values.length];

        // 3. Вычитаем среднее из каждого элемента
        for (int i = 0; i < values.length; i++) {
            result[i] = values[i] - mean;
        }

        return result;
    }
}