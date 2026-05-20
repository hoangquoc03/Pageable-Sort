package org.example.pageableandsort.Services;

import org.example.pageableandsort.Dtos.PageResponse;
import org.example.pageableandsort.Dtos.StudentResponse;
import org.example.pageableandsort.Models.StudentStatus;
import org.example.pageableandsort.Repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public PageResponse<StudentResponse> getPagedStudents(
            int page, int size, String sortBy, Sort.Direction direction, StudentStatus status, String keyword) {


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

        Page<StudentResponse> studentPage = studentRepository.findAllStudentFilters(status, searchKeyword, pageable);

        PageResponse<StudentResponse> finalResult = new PageResponse<>();
        finalResult.setItems(studentPage.getContent());
        finalResult.setPage(studentPage.getNumber());
        finalResult.setSize(studentPage.getSize());
        finalResult.setTotalItems(studentPage.getTotalElements());
        finalResult.setTotalPages(studentPage.getTotalPages());
        finalResult.setLast(studentPage.isLast());

        return finalResult;
    }
}
