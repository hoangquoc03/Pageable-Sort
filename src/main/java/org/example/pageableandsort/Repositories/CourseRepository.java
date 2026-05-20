package org.example.pageableandsort.Repositories;

import org.example.pageableandsort.Models.Course;
import org.example.pageableandsort.Models.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public  interface CourseRepository extends JpaRepository<Course, Long> {
    @Query(value = "SELECT c FROM Course c WHERE c.status = :status",
            countQuery = "SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    Page<Course> findAllByStatus(@Param("status") CourseStatus status, Pageable pageable);
}
