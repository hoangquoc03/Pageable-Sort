package org.example.pageableandsort.Dtos;

import org.example.pageableandsort.Models.CourseStatus;

public class CourseResponseV2 {
    private Long is;
    private String title;
    private CourseStatus status;

    public CourseResponseV2() {
    }

    public CourseResponseV2(Long is, String title, CourseStatus status) {
        this.is = is;
        this.title = title;
        this.status = status;
    }

    public Long getIs() {
        return is;
    }

    public void setIs(Long is) {
        this.is = is;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }
}
