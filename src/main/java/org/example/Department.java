package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /*
    Checks if the department name only contains letters and spaces.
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

    /*
    One arg constructor for departmentName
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
        this.departmentName = departmentName;
    }

    /*
    Setter for departmentName
     */
    public void setDepartmentName(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentName = null;
            return;
        }
        this.departmentName = departmentName;
    }
}