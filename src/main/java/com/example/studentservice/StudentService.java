package com.example.studentservice;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public UploadResponse uploadFile(MultipartFile file, String delimiter, boolean hasHeader) throws Exception {
        String splitRegex = "comma".equalsIgnoreCase(delimiter) ? "," : "\\t";
        final int BATCH_SIZE = 10_000;

        AtomicLong processed = new AtomicLong();
        AtomicLong invalid = new AtomicLong();
        AtomicLong saved = new AtomicLong();

        List<StudentModel> batch = new ArrayList<>(BATCH_SIZE);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            reader.lines()
                    .skip(hasHeader ? 1 : 0)
                    .forEachOrdered(line -> {
                        processed.incrementAndGet();
                        try {
                            String[] f = line.split(splitRegex, -1);
                            if (f.length < 7) {
                                invalid.incrementAndGet();
                                return;
                            }

                            StudentModel s = new StudentModel(
                                    f[0].trim(),
                                    f[1].trim(),
                                    LocalDate.parse(f[2].trim()),
                                    Integer.parseInt(f[3].trim()),
                                    Double.parseDouble(f[4].trim()),
                                    f[5].trim(),
                                    f[6].trim().toLowerCase(),
                                    false,
                                    null
                            );

                            batch.add(s);
                            if (batch.size() >= BATCH_SIZE) {
                                repo.saveAll(batch);
                                saved.addAndGet(batch.size());
                                batch.clear();
                            }
                        } catch (Exception ex) {
                            invalid.incrementAndGet();
                        }
                    });
        }

        if (!batch.isEmpty()) {
            repo.saveAll(batch);
            saved.addAndGet(batch.size());
            batch.clear();
        }

        return new UploadResponse(processed.get(), saved.get(), invalid.get());
    }

    public List<StudentModel> findEligible(int minAge, int completedGrade) {
        LocalDate cutoff = LocalDate.now().minusYears(minAge);
        return repo.findByIsDeletedFalseAndGradeGreaterThanEqualAndDobLessThanEqual(completedGrade, cutoff);
    }

    public Optional<StudentModel> updateStatus(String studentId, String status) {
        return repo.findByStudentIdAndIsDeletedFalse(studentId)
                .map(s -> {
                    s.setStatus(status.toLowerCase());
                    return repo.save(s);
                });
    }

    public boolean softDelete(String studentId) {
        return repo.findByStudentIdAndIsDeletedFalse(studentId)
                .map(s -> {
                    s.setDeleted(true);
                    s.setDeletedAt(LocalDate.now());
                    repo.save(s);
                    return true;
                }).orElse(false);
    }
}
