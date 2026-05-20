package org.example.pageableandsort.Repositories;

import org.example.pageableandsort.Dtos.CourseResponseV2;
import org.example.pageableandsort.Models.Course;
import org.example.pageableandsort.Models.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query(
            value = "SELECT c FROM Course c WHERE c.status = :status",
            countQuery = "SELECT COUNT(c) FROM Course c WHERE c.status = :status"
    )
    Page<Course> findAllByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );

    @Query(
            value = "SELECT new CourseResponseV2(c.id, c.title, c.status) " +
                    "FROM Course c WHERE c.status = :status",
            countQuery = "SELECT COUNT(c) FROM Course c WHERE c.status = :status"
    )
    Page<CourseResponseV2> findAllByStatusProjection(
            @Param("status") CourseStatus status,
            Pageable pageable
    );
    @Query(value = "SELECT new CourseResponseV2(c.id, c.title, c.status) " +
            "FROM Course c " +
            "WHERE (:status IS NULL OR c.status = :status) " +
            "AND (:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')))",
            countQuery = "SELECT COUNT(c) FROM Course c " +
                    "WHERE (:status IS NULL OR c.status = :status) " +
                    "AND (:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<CourseResponseV2> findAllByFiltersProjection(
            @Param("status") CourseStatus status,
            @Param("keyword") String keyword,
            Pageable pageable);
}