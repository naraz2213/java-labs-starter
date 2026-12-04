package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    private final SampleFileLoader loader = new SampleFileLoader();

    @Test
    void shouldLoadValidFile() throws IOException {
        Path file = tempDir.resolve("valid.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;READY",
                "S-102;dog;camera-2;256;PENDING"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertFalse(result.hasErrors());
        assertEquals(2, result.samples().size());
        assertEquals(new DataSample("S-101", "cat", "camera-1", 128, SampleStatus.READY), result.samples().get(0));
        assertEquals(new DataSample("S-102", "dog", "camera-2", 256, SampleStatus.PENDING), result.samples().get(1));
    }

    @Test
    void shouldSupportCyrillicAndUnicodeText() throws IOException {
        Path file = tempDir.resolve("unicode.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "С-201;рыжий_кот_🐱;камера-север;512;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertFalse(result.hasErrors());
        assertEquals(1, result.samples().size());
        assertEquals("рыжий_кот_🐱", result.samples().get(0).label());
        assertEquals("камера-север", result.samples().get(0).source());
    }

    @Test
    void shouldReportBlankFieldError() throws IOException {
        Path file = tempDir.resolve("blank_field.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;;camera-1;128;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.samples().isEmpty());
        assertEquals(1, result.errors().size());
        assertEquals(2, result.errors().get(0).lineNumber());
        assertEquals("label", result.errors().get(0).field());
    }

    @Test
    void shouldReportInvalidNumberError() throws IOException {
        Path file = tempDir.resolve("invalid_number.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;not_a_number;READY",
                "S-102;dog;camera-2;-5;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.samples().isEmpty());
        assertEquals(2, result.errors().size());
        assertEquals(2, result.errors().get(0).lineNumber());
        assertEquals("featureCount", result.errors().get(0).field());
        assertEquals(3, result.errors().get(1).lineNumber());
        assertEquals("featureCount", result.errors().get(1).field());
    }

    @Test
    void shouldReportUnknownStatusError() throws IOException {
        Path file = tempDir.resolve("unknown_status.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;ARCHIVED"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.samples().isEmpty());
        assertEquals(1, result.errors().size());
        assertEquals(2, result.errors().get(0).lineNumber());
        assertEquals("status", result.errors().get(0).field());
    }

    @Test
    void shouldReportWrongColumnCountError() throws IOException {
        Path file = tempDir.resolve("wrong_columns.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128",
                "S-102;dog;camera-2;256;READY;extra"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.samples().isEmpty());
        assertEquals(2, result.errors().size());
        assertEquals(2, result.errors().get(0).lineNumber());
        assertEquals("row", result.errors().get(0).field());
        assertEquals(3, result.errors().get(1).lineNumber());
        assertEquals("row", result.errors().get(1).field());
    }

    @Test
    void shouldKeepValidRowsAndCollectErrorsTogether() throws IOException {
        Path file = tempDir.resolve("mixed.csv");
        Files.write(file, List.of(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;READY",
                "S-102;;camera-2;256;PENDING",
                "S-103;bird;camera-3;64;ERROR",
                "S-104;fox;camera-4;abc;UNKNOWN"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertEquals(2, result.samples().size());
        assertEquals("S-101", result.samples().get(0).id());
        assertEquals("S-103", result.samples().get(1).id());

        assertEquals(3, result.errors().size());
        assertEquals(3, result.errors().get(0).lineNumber());
        assertEquals("label", result.errors().get(0).field());
        assertEquals(5, result.errors().get(1).lineNumber());
        assertEquals("featureCount", result.errors().get(1).field());
        assertEquals(5, result.errors().get(2).lineNumber());
        assertEquals("status", result.errors().get(2).field());
    }

    @Test
    void shouldThrowDataLoadingExceptionWithCauseWhenFileIsMissing() {
        Path missingFile = tempDir.resolve("does_not_exist.csv");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(missingFile)
        );

        assertNotNull(exception.getCause());
        assertInstanceOf(IOException.class, exception.getCause());
    }

    @Test
    void shouldReportInvalidHeader() throws IOException {
        Path file = tempDir.resolve("bad_header.csv");
        Files.write(file, List.of(
                "wrong;header;columns",
                "S-101;cat;camera-1;128;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.samples().isEmpty());
        assertEquals(1, result.errors().size());
        assertEquals(1, result.errors().get(0).lineNumber());
        assertEquals("header", result.errors().get(0).field());
    }
}
