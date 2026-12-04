package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    @Test
    void shouldPerformCrudAndPreserveInsertionOrder() {
        Repository<String, Observation> repo = new Repository<>();
        Observation obs1 = new Observation("1", "RAW", "Cam", 5);
        Observation obs2 = new Observation("2", "VALID", "Mic", 10);

        repo.save("1", obs1);
        repo.save("2", obs2);

        assertEquals(2, repo.size());
        assertEquals(Optional.of(obs1), repo.findById("1"));
        assertEquals(List.of(obs1, obs2), repo.findAll());

        assertTrue(repo.deleteById("1"));
        assertEquals(1, repo.size());
        assertTrue(repo.findById("1").isEmpty());
    }
}
