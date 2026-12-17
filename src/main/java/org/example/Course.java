package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * represents a course with an automatically generated id (C-D01-01, C-D01-02, ...)
 * it holds its assignments and its registered students
 */
@Getter
@Setter
@EqualsAndHashCode(exclude = "registeredStudents")
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;

    @Getter
    private static int nextId = 1;

    /**
     * creates a course with an automatically generated id and empty lists
     * the name is stored in title case
     *
     * @param courseName the name of the course
     * @param credits    the number of credits
     * @param department the department of the course
     */
    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId);
        nextId++;
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * checks if the weights of all assignments add up to 100
     *
     * @return true if the total weight is 100, false otherwise
     */
    public boolean isAssignmentWeightValid() {
        double total = 0;
        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }
        return Math.abs(total - 100) < 0.0001;
    }

    /**
     * registers a student in this course
     * uses the student's registerCourse so both sides stay in sync
     *
     * @param student the student to register
     * @return false if the student is already registered, true otherwise
     */
    public boolean registerStudent(Student student) {
        return student.registerCourse(this);
    }

    /**
     * calculates the weighted average score of every student, in the same order
     * as the registered students, a missing score counts as 0
     *
     * @return the rounded weighted average of each student
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * adds a new assignment to the course, with a null score for every registered student
     *
     * @param assignmentName the name of the assignment
     * @param weight         the weight of the assignment
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * generates random scores for every assignment and student,
     * then calculates the final score of each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        calcStudentsAverage();
    }

    /**
     * displays the scores of the course in a table, with the average of each
     * assignment and the final score of each student
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);

        System.out.printf("%-25s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        int[] finalScores = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-25s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", score == null ? "-" : score);
            }
            System.out.printf("%15d%n", finalScores[i]);
        }

        System.out.printf("%-25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * sets the course name in title case
     *
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * converts the course to a short string with the id, name, credits and department name
     *
     * @return the simplified string
     */
    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                '}';
    }

    /**
     * converts the course to a string with all of its information,
     * students only show their id, name and department name,
     * and the last part shows if the assignment weights are valid
     *
     * @return the string
     */
    @Override
    public String toString() {
        StringBuilder students = new StringBuilder();
        for (Student student : registeredStudents) {
            students.append(student.toSimplifiedString()).append(" ");
        }
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + department.getDepartmentName() + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=[" + students.toString().trim() + "]" +
                ", assignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }
}