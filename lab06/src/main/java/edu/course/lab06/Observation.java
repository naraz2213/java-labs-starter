package edu.course.lab06;

public record Observation(
        String id,
        String status,
        String source,
        int featureCount
) {
}
