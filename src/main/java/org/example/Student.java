package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * represents a student with an automatically generated id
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


}