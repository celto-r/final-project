package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * represents a student with an automatically generated id (S000001, S000002, ...)
 */
@Getter
@Setter
@EqualsAndHashCode(exclude = "registeredCourses")
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    @Getter
    private static int nextId = 1;

    /**
     * the gender of a student
     */
    public enum Gender {
        MALE, FEMALE
    }

    /**
     * creates a student with an automatically generated id and an empty list of courses
     * the name is stored in title case
     *
     * @param studentName the name of the student
     * @param gender the gender of the student
     * @param address the address of the student
     * @param department the department of the student
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * registers this student in a course
     * adds the course to the student's registered courses, adds the student to the
     * course's registered students, and adds a null score to each assignment of the course
     *
     * @param course the course to register in
     * @return false if the course is already registered, true otherwise
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        return true;
    }

    /**
     * drops a course
     * removes the course from the student's registered courses, removes the student
     * from the course's registered students, and removes the student's scores
     *
     * @param course the course to drop
     * @return false if the course is not registered, true otherwise
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        int index = course.getRegisteredStudents().indexOf(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }
        course.getRegisteredStudents().remove(index);
        registeredCourses.remove(course);
        return true;
    }

    /**
     * sets the student name in title case
     *
     * @param studentName the new name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * converts the student to a short string with the id, name and department name
     *
     * @return the simplified string
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    /**
     * converts the student to a string with all of its information
     * registered courses only show their id, name and department name
     *
     * @return the string
     */
    @Override
    public String toString() {
        String courses = "";
        for (Course course : registeredCourses) {
           // courses += course.toSimplifiedString() + " "; (temporarily disable d so it doesnt highlight in red)
        }
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[" + courses.trim() + "]" +
                '}';
    }
}