package org.example.pageableandsort.Controllers;

import org.example.pageableandsort.Dtos.ApiResponse;
import org.example.pageableandsort.Dtos.CourseResponseV2;
import org.example.pageableandsort.Dtos.PageResponse;
import org.example.pageableandsort.Models.CourseStatus;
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
    public ResponseEntity<ApiResponse<PageResponse<CourseResponseV2>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            @RequestParam(defaultValue = "ACTIVE") CourseStatus status) {

        // Gọi phương thức Projection mới tối ưu hiệu năng
        PageResponse<CourseResponseV2> pagedData = courseService.getPagedCoursesProjection(page, size, sortBy, direction, status);

        ApiResponse<PageResponse<CourseResponseV2>> response = new ApiResponse<>("Success", pagedData);
        return ResponseEntity.ok(response);
    }
}
