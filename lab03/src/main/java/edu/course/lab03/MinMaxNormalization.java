package edu.course.lab03;

public class MinMaxNormalization implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        if (values == null || values.length == 0) {
            return new double[0];
        }

        double min = values[0];
        double max = values[0];

        // 1. Ищем минимум и максимум
        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) {
                min = values[i];
            }
            if (values[i] > max) {
                max = values[i];
            }
        }

        // 2. Создаем НОВЫЙ массив (по условию входной массив нельзя менять!)
        double[] result = new double[values.length];

        // 3. Защита от деления на ноль (если все числа одинаковые)
        if (max == min) {
            return result; // вернется массив из нулей
        }

        // 4. Сама формула: (x - min) / (max - min)
        for (int i = 0; i < values.length; i++) {
            result[i] = (values[i] - min) / (max - min);
        }

        return result;
    }
}
