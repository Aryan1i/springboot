package com.aryan.hibernate;

import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class StudentCourseId {

    private int studentId;
    private int courseId;

    public StudentCourseId() {
    }

    public StudentCourseId(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }


	public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof StudentCourseId)) return false;

        StudentCourseId that = (StudentCourseId) obj;

        return studentId == that.studentId &&
               courseId == that.courseId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, courseId);
    }
}