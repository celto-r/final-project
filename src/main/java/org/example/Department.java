package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

/**
 * represents a department with an automatically generated id (D01, D02, ...)
 */
@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;

    /**
     * checks if a department name is valid
     * a valid name is not empty and contains only letters and spaces
     *
     * @param departmentName the name to check
     * @return true if the name is valid, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }
        String letters = "abcdefghijklmnopqrstuvwxyz";
        String name = departmentName.toLowerCase();

        for (int i = 0; i < name.length(); i++) {
            String chosen = name.substring(i, i + 1);
            if (!letters.contains(chosen) && !chosen.equals(" ")) {
                return false;
            }
        }
        return true;
    }

    /**
     * creates a department with an automatically generated id
     * the name is stored in title case
     * if the name is invalid, all fields are set to null
     *
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
            return;
        }
        if (nextId < 10) {
            this.departmentId = "D0" + nextId;
        } else {
            this.departmentId = "D" + nextId;
        }
        nextId++;
        this.departmentName = Util.toTitleCase(departmentName);
    }

    /**
     * sets the department name in title case, only if it is valid
     * an invalid name leaves the current name unchanged
     *
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            return;
        }
        this.departmentName = Util.toTitleCase(departmentName);
    }
}