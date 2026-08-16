package com.devjoint.librarymanagementsystem.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Stream;

@Service
@Slf4j
public class ScheduledCleanupService {

    private static final String UPLOAD_DIR = "uploads";

    private static final long FILE_RETENTION_DAYS = 7;

    @Scheduled(cron = "0 0 0 * * *") // hər gün saat 00:00-da metod avtomatik işləyəcək.
    public void cleanupOldFiles() {

        Path uploadPath = Paths.get(UPLOAD_DIR);

        if (!Files.exists(uploadPath)) {
            log.info("Upload directory does not exist. Nothing to clean.");
            return;
        }

        Instant cutoffTime = Instant.now()
                .minus(FILE_RETENTION_DAYS, ChronoUnit.DAYS);

        try (Stream<Path> files = Files.list(uploadPath)) {

            files.filter(Files::isRegularFile)
                    .filter(path -> isOlderThan(path, cutoffTime))
                    .forEach(this::deleteFile);

        } catch (IOException e) {
            log.error("Failed to clean upload directory.", e);
        }
    }

    private boolean isOlderThan(Path path, Instant cutoffTime) {

        try {
            Instant lastModifiedTime =
                    Files.getLastModifiedTime(path).toInstant();

            return lastModifiedTime.isBefore(cutoffTime);

        } catch (IOException e) {
            log.warn("Could not read file metadata: {}", path, e);
            return false;
        }
    }

    private void deleteFile(Path path) {

        try {
            Files.deleteIfExists(path);

            log.info("Deleted old file: {}", path.getFileName());

        } catch (IOException e) {
            log.error(
                    "Could not delete file: {}",
                    path.getFileName(),
                    e
            );
        }
    }
}