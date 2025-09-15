package com.example.studentservice;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends MongoRepository<StudentModel, String> {
    Optional<StudentModel> findByStudentIdAndIsDeletedFalse(String studentId);

    List<StudentModel> findByIsDeletedFalseAndGradeGreaterThanEqualAndDobLessThanEqual(
            int grade, LocalDate dobCutoff
    );
}
