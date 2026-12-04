package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ObservationAnalytics {

    public Map<String, Integer> countByStatus(List<Observation> observations) {
        Map<String, Integer> counts = new HashMap<>();
        for (Observation obs : observations) {
            String status = obs.status();
            counts.put(status, counts.getOrDefault(status, 0) + 1);
        }
        return counts;
    }

    public Set<String> findUniqueSources(List<Observation> observations) {
        Set<String> sources = new LinkedHashSet<>();
        for (Observation obs : observations) {
            sources.add(obs.source());
        }
        return sources;
    }

    public List<Observation> sortByFeatureCountAndId(List<Observation> observations) {
        List<Observation> sorted = new ArrayList<>(observations);
        sorted.sort(Comparator.comparingInt(Observation::featureCount)
                .thenComparing(Observation::id));
        return sorted;
    }
}
