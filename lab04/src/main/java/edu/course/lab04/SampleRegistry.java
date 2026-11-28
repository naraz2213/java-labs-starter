package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class SampleRegistry {

    private final Map<SampleId, DataSample> storage = new HashMap<>();

    /** Добавить или заменить значение по ключу. */
    public void put(SampleId id, DataSample sample) {
        storage.put(
                Objects.requireNonNull(id, "id"),
                Objects.requireNonNull(sample, "sample"));
    }

    /** Получить значение по ключу (или null, если нет). */
    public DataSample get(SampleId id) {
        return storage.get(id);
    }

    /** Удалить значение по ключу. */
    public DataSample remove(SampleId id) {
        return storage.remove(id);
    }

    /** Проверить наличие ключа. */
    public boolean containsKey(SampleId id) {
        return storage.containsKey(id);
    }

    /** Текущее количество записей. */
    public int size() {
        return storage.size();
    }
}