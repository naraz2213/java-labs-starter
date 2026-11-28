package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SampleRegistryTest {

    // ── Эксперимент 1: два логически равных ключа находят одно значение ──
    @Test
    void equalKeysFindSameValue() {
        SampleRegistry registry = new SampleRegistry();
        SampleId writer = new SampleId("iris", 7);
        SampleId reader = new SampleId("iris", 7); // другой экземпляр, те же данные
        DataSample sample = new DataSample("цветок iris #7");

        registry.put(writer, sample);

        assertSame(sample, registry.get(reader));
    }

    // ── Эксперимент 2: повторный put с равным ключом заменяет значение ──
    @Test
    void repeatedPutReplacesValueAndKeepsSize() {
        SampleRegistry registry = new SampleRegistry();

        registry.put(new SampleId("mnist", 1), new DataSample("старое"));
        registry.put(new SampleId("mnist", 1), new DataSample("новое"));

        assertEquals(1, registry.size());
        assertEquals("новое", registry.get(new SampleId("mnist", 1)).getDescription());
    }

    // ── Эксперимент 3: коллизия — разные equals, одинаковый hashCode ──
    @Test
    void collisionKeysKeepDifferentValues() {
        CollisionKey a = new CollisionKey("first");
        CollisionKey b = new CollisionKey("second");

        // Контракт: равны ли? Нет. А хеш-код — одинаковый. Это коллизия.
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, b);

        Map<CollisionKey, String> map = new HashMap<>();
        map.put(a, "значение-А");
        map.put(b, "значение-Б");

        // Оба значения сохранены отдельно, несмотря на коллизию.
        assertEquals(2, map.size());
        assertEquals("значение-А", map.get(a));
        assertEquals("значение-Б", map.get(b));
    }

    // ── Эксперимент 4: equals(null) и equals(другой тип) → false ──
    @Test
    void equalsReturnsFalseForNullOrOtherType() {
        SampleId id = new SampleId("iris", 1);

        assertFalse(id.equals(null));
        assertFalse(id.equals("iris"));
        assertFalse(id.equals(new DataSample("iris")));
    }

    // ── Эксперимент 5: изменяемый «учебный» ключ ломает поиск после мутации ──
    @Test
    void mutableKeyBreaksLookupAfterMutation() {
        MutableKey key = new MutableKey("iris", 1);
        Map<MutableKey, String> map = new HashMap<>();
        map.put(key, "значение");

        // Пока не мутировали — поиск по «такому же» ключу работает.
        assertEquals("значение", map.get(new MutableKey("iris", 1)));

        // Меняем поле, участвующее в equals/hashCode.
        key.setName("mnist");

        // Теперь ни старый, ни новый логический ключ не находят запись:
        assertNull(map.get(new MutableKey("iris", 1)));
        assertNull(map.get(new MutableKey("mnist", 1)));

        // Но запись физически осталась в мапе.
        assertEquals(1, map.size());
    }

    // ── Дополнительно: базовые операции registry ──
    @Test
    void removeAndContainsKeyWork() {
        SampleRegistry registry = new SampleRegistry();
        SampleId id = new SampleId("iris", 1);
        registry.put(id, new DataSample("x"));

        assertTrue(registry.containsKey(id));
        assertEquals("x", registry.remove(id).getDescription());
        assertFalse(registry.containsKey(id));
        assertEquals(0, registry.size());
    }

    // ══════════════════════════════════════════════════════════════════
    // Helper-классы ТОЛЬКО для тестовых экспериментов
    // ══════════════════════════════════════════════════════════════════

    /** Ключ с намеренно постоянным hashCode — демонстрация коллизии. */
    private static final class CollisionKey {
        private final String name;

        CollisionKey(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            return name.equals(((CollisionKey) other).name);
        }

        @Override
        public int hashCode() {
            return 42; // специально одинаковый для всех
        }
    }

    /** Изменяемый ключ — демонстрация, почему так делать НЕЛЬЗЯ. */
    private static final class MutableKey {
        private String name;
        private final int number;

        MutableKey(String name, int number) {
            this.name = name;
            this.number = number;
        }

        void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            MutableKey that = (MutableKey) other;
            return number == that.number && Objects.equals(name, that.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, number);
        }
    }
}