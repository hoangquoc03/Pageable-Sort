package org.example.pageableandsort.Services;

import org.example.pageableandsort.Dtos.CourseResponse;
import org.example.pageableandsort.Dtos.PageResponse; // Import class mới của bạn
import org.example.pageableandsort.Models.Course;
import org.example.pageableandsort.Repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // SỬA TẠI ĐÂY: Đổi Page thành PageResponse
    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        if (page < 0) {
            page = 0;
        }

        String sortField = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy;
        Sort sort = Sort.by(direction, sortField);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage = courseRepository.findAll(pageable);

        Page<CourseResponse> responsePage = coursePage.map(this::convertToResponse);

        PageResponse<CourseResponse> finalResult = new PageResponse<>();
        finalResult.setItems(responsePage.getContent());
        finalResult.setPage(responsePage.getNumber());
        finalResult.setSize(responsePage.getSize());
        finalResult.setTotalItems(responsePage.getTotalElements());
        finalResult.setTotalPages(responsePage.getTotalPages());
        finalResult.setLast(responsePage.isLast());

        return finalResult;
    }

    private CourseResponse convertToResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setTitle(course.getTitle());
        return response;
    }
}
