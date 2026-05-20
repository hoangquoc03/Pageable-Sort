package org.example.pageableandsort.Controllers;

import org.example.pageableandsort.Dtos.ApiResponse;
import org.example.pageableandsort.Dtos.PageResponse;
import org.example.pageableandsort.Dtos.StudentResponse;
import org.example.pageableandsort.Models.StudentStatus;
import org.example.pageableandsort.Services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<StudentResponse>>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) Sort.Direction direction,
            @RequestParam(required = false) StudentStatus status,
            @RequestParam(required = false) String keyword) {

        PageResponse<StudentResponse> pagedStudents = studentService.getPagedStudents(
                page, size, sortBy, direction, status, keyword);

        ApiResponse<PageResponse<StudentResponse>> response = new ApiResponse<>("Success", pagedStudents);
        return ResponseEntity.ok(response);
    }
}
