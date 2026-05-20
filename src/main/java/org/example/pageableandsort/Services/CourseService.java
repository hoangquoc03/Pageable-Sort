package org.example.pageableandsort.Services;

import org.example.pageableandsort.Dtos.CourseResponseV2;
import org.example.pageableandsort.Dtos.PageResponse;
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

    public PageResponse<CourseResponseV2> getPagedCoursesProjection(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        if (page < 0) {
            page = 0;
        }

        String sortField = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy;
        Sort sort = Sort.by(direction, sortField);
        Pageable pageable = PageRequest.of(page, size, sort);

        // Gọi hàm Projection: Trả về trực tiếp Page<CourseResponseV2> từ database
        Page<CourseResponseV2> responsePage = courseRepository.findAllByStatusProjection(status, pageable);

        // Đóng gói metadata vào PageResponse Wrapper
        PageResponse<CourseResponseV2> finalResult = new PageResponse<>();
        finalResult.setItems(responsePage.getContent());
        finalResult.setPage(responsePage.getNumber());
        finalResult.setSize(responsePage.getSize());
        finalResult.setTotalItems(responsePage.getTotalElements());
        finalResult.setTotalPages(responsePage.getTotalPages());
        finalResult.setLast(responsePage.isLast());

        return finalResult;
    }
}
