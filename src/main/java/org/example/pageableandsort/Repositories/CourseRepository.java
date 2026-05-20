package org.example.pageableandsort.Repositories;

import org.example.pageableandsort.Models.Course;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public  interface CourseRepository extends JpaRepository<Course, Long> {

}
