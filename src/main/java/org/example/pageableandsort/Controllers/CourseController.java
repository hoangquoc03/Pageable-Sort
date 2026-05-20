package org.example.pageableandsort.Controllers;

import org.example.pageableandsort.Dtos.ApiResponse;
import org.example.pageableandsort.Dtos.CourseResponse;
import org.example.pageableandsort.Dtos.PageResponse;
import org.example.pageableandsort.Models.CourseStatus; // Import enum status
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
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            @RequestParam(defaultValue = "ACTIVE") CourseStatus status) { // Thêm bộ lọc status tại đây

        // Gọi hàm xử lý theo trạng thái ở tầng Service
        PageResponse<CourseResponse> pagedData = courseService.getPagedCoursesByStatus(page, size, sortBy, direction, status);

        ApiResponse<PageResponse<CourseResponse>> response = new ApiResponse<>("Success", pagedData);
        return ResponseEntity.ok(response);
    }
}
