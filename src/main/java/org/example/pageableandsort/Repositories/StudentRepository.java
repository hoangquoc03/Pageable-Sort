package org.example.pageableandsort.Repositories;

import org.example.pageableandsort.Models.Student;
import org.example.pageableandsort.Models.StudentStatus;
import org.example.pageableandsort.Dtos.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(value = "SELECT new org.example.pageableandsort.Dtos.StudentResponse(s.id, s.name, s.status) " +
            "FROM Student s " +
            "WHERE (:status IS NULL OR s.status = :status) " +
            "AND (:keyword IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')))",
            countQuery = "SELECT COUNT(s) FROM Student s " +
                    "WHERE (:status IS NULL OR s.status = :status) " +
                    "AND (:keyword IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<StudentResponse> findAllStudentFilters(
            @Param("status") StudentStatus status,
            @Param("keyword") String keyword,
            Pageable pageable);
}
