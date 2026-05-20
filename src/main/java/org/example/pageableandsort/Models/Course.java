package org.example.pageableandsort.Models;

public class Course {

    private long id;
    private String title;
    private String status;
    private int íntructorId;

    public Course() {
    }

    public Course(long id, String title, String status, int íntructorId) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.íntructorId = íntructorId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getÍntructorId() {
        return íntructorId;
    }

    public void setÍntructorId(int íntructorId) {
        this.íntructorId = íntructorId;
    }
}
