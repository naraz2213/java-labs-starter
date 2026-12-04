package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ObservationAnalyticsTest {

    private final ObservationAnalytics analytics = new ObservationAnalytics();

    private final List<Observation> sampleData = List.of(
            new Observation("OBS-03", "VALIDATED", "SensorA", 12),
            new Observation("OBS-01", "RAW", "SensorB", 8),
            new Observation("OBS-02", "VALIDATED", "SensorA", 8),
            new Observation("OBS-04", "ERROR", "Camera1", 20)
    );

    @Test
    void shouldCountObservationsByStatus() {
        Map<String, Integer> result = analytics.countByStatus(sampleData);

        assertEquals(3, result.size());
        assertEquals(2, result.get("VALIDATED"));
        assertEquals(1, result.get("RAW"));
        assertEquals(1, result.get("ERROR"));
    }

    @Test
    void shouldFindUniqueSources() {
        Set<String> sources = analytics.findUniqueSources(sampleData);

        assertEquals(Set.of("SensorA", "SensorB", "Camera1"), sources);
        assertEquals(3, sources.size());
    }

    @Test
    void shouldSortByFeatureCountAndIdWithoutMutatingSource() {
        List<Observation> sorted = analytics.sortByFeatureCountAndId(sampleData);

        // Проверяем порядок: сначала 8 признаков (OBS-01, затем OBS-02), потом 12 (OBS-03), потом 20 (OBS-04)
        assertEquals(List.of("OBS-01", "OBS-02", "OBS-03", "OBS-04"),
                sorted.stream().map(Observation::id).toList());

        // Проверяем, что исходный список не изменился
        assertEquals("OBS-03", sampleData.get(0).id());
    }
}
