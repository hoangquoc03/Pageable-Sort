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
            @RequestParam(required = false) Sort.Direction direction,
            @RequestParam(required = false) CourseStatus status,
            @RequestParam(required = false) String keyword) {

        PageResponse<CourseResponseV2> pagedData = courseService.getPagedCoursesUpgraded(
                page, size, sortBy, direction, status, keyword);

        ApiResponse<PageResponse<CourseResponseV2>> response = new ApiResponse<>("Success", pagedData);
        return ResponseEntity.ok(response);
    }
}
