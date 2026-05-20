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

    public PageResponse<CourseResponseV2> getPagedCoursesUpgraded(
            int page, int size, String sortBy, Sort.Direction direction, CourseStatus status, String keyword) {

        if (page < 0) {
            page = 0;
        }

        Sort sort = Sort.unsorted();
        if (direction != null) {
            String sortField = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy;
            sort = Sort.by(direction, sortField);
        }

        Pageable pageable = PageRequest.of(page, size, sort);


        String searchKeyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();


        Page<CourseResponseV2> responsePage = courseRepository.findAllByFiltersProjection(status, searchKeyword, pageable);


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
