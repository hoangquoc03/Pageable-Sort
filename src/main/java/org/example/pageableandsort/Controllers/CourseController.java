package org.example.pageableandsort.Controllers;

import org.example.pageableandsort.Dtos.ApiResponse;
import org.example.pageableandsort.Dtos.CourseResponse;
import org.example.pageableandsort.Dtos.PageResponse; // Thêm import này
import org.example.pageableandsort.Services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    // Đổi kiểu dữ liệu bọc bên trong ApiResponse thành PageResponse<CourseResponse>
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {

        PageResponse<CourseResponse> pagedData = courseService.getPagedCourses(page, size, sortBy, direction);

        ApiResponse<PageResponse<CourseResponse>> response = new ApiResponse<>("Success", pagedData);
        return ResponseEntity.ok(response);
    }
}
