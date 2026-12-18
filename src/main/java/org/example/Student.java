package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Setter
@EqualsAndHashCode
@Getter
@ToString
public class Student {
    String studentId;
    String studentName;
    Gender gender;
    Address address;
    Department department;
    List<Course> registeredCourses;
    static int nextId = 1;


    /**
     * Registers a course. Adds the student to the course's registeredStudents list
     * @param course the course the student registers for
     * @return true if registration is successful, otherwise false
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course) || course == null) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * Drops a course, removes the course from the student's registeredCourses list and vice versa
     * @param course the course the student wants to drop
     * @return true if the course drop is successful, otherwise false
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.registeredStudents.remove(this);
        int index = course.getRegisteredStudents().indexOf(this);
        for (Assignment a : course.getAssignments()) {
            a.getScores().remove(index);
        }
        course.getFinalScores().remove(index);
        course.getRegisteredStudents().remove(index);
        registeredCourses.remove(course);
        return true;
    }

    public Student(String studentName, Gender gender, Address address, Department department, List<Course> registeredCourses) {
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.studentId = String.format("S%06d", nextId++);
        this.registeredCourses = new ArrayList<>();
    }

    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", departmentName=").append(department.getDepartmentName());
        sb.append('}');
        return sb.toString();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
