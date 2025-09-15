package com.example.studentservice;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Upload students from a .txt file")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UploadResponse> upload(
            @RequestPart("file") MultipartFile file,
            @RequestParam(defaultValue = "comma") String delimiter,
            @RequestParam(defaultValue = "true") boolean header
    ) throws Exception {
        return ResponseEntity.ok(service.uploadFile(file, delimiter, header));
    }

    @Operation(summary = "List students eligible by minAge and grade")
    @GetMapping("/eligible")
    public ResponseEntity<List<StudentModel>> eligible(
            @RequestParam(defaultValue = "15") int minAge,
            @RequestParam(defaultValue = "10") int grade
    ) {
        return ResponseEntity.ok(service.findEligible(minAge, grade));
    }

    @Operation(summary = "Update student status")
    @PatchMapping("/{studentId}/status")
    public ResponseEntity<StudentModel> updateStatus(
            @PathVariable String studentId,
            @Valid @RequestBody UpdateStatusRequest body
    ) {
        return service.updateStatus(studentId, body.getStatus())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Soft delete a student")
    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> softDelete(@PathVariable String studentId) {
        return service.softDelete(studentId) ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
