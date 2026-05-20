package org.example.pageableandsort.Dtos;

import org.example.pageableandsort.Models.StudentStatus;

public class StudentResponse {
    private Long id;
    private String name;
    private StudentStatus status;

    public StudentResponse() {}

    // Constructor này bắt buộc đầy đủ tham số để phục vụ JPQL Constructor Expression
    public StudentResponse(Long id, String name, StudentStatus status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
}
