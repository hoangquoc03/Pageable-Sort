package org.example.pageableandsort.Services;

import org.example.pageableandsort.Dtos.CourseResponse;
import org.example.pageableandsort.Dtos.PageResponse;
import org.example.pageableandsort.Models.Course;
import org.example.pageableandsort.Models.CourseStatus;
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

    public PageResponse<CourseResponse> getPagedCoursesByStatus(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        // 1. Safety check cho page
        if (page < 0) {
            page = 0;
        }

        // 2. Logic sắp xếp
        String sortField = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy;
        Sort sort = Sort.by(direction, sortField);

        // 3. Tạo đối tượng Pageable
        Pageable pageable = PageRequest.of(page, size, sort);

        // 4. Gọi hàm custom JPQL từ Repository thay vì findAll() mặc định
        Page<Course> coursePage = courseRepository.findAllByStatus(status, pageable);

        // 5. Map danh sách sang DTO
        Page<CourseResponse> responsePage = coursePage.map(this::convertToResponse);

        // 6. Đóng gói kết quả vào PageResponse Wrapper giống bài trước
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
