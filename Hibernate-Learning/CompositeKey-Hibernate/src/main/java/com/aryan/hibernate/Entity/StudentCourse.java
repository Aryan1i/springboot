package com.aryan.hibernate.Entity;

import com.aryan.hibernate.StudentCourseId;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_course")
public class StudentCourse {

    @EmbeddedId
    private StudentCourseId id;

    private String studentName;
    private String courseName;

    public StudentCourse() {
    }

    public StudentCourse(StudentCourseId id,
                         String studentName,
                         String courseName) {

        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
    }

    public StudentCourseId getId() {
        return id;
    }

    public void setId(StudentCourseId id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "StudentCourse {" +
                "studentId=" + id.getStudentId() +
                ", courseId=" + id.getCourseId() +
                ", studentName='" + studentName + '\'' +
                ", courseName='" + courseName + '\'' +
                '}';
    }
}