# Introduction to Programming – Final Project

**Student name:** Zi Jing Wang
**Student number:** 2673827

## About this project

This is a final project for the Introduction to Programming course. It's a small
Java program that models a school's course system: departments, students (with
their addresses), courses, and the assignments inside each course.

Students can register for a course or drop it, random scores can be generated for
every assignment, and each course can print a table showing everyone's scores, the
average of each assignment, and each student's final (weighted) score.

The project uses **Lombok** to generate the simple methods (getters, setters, `equals`,
and some `toString`), so the classes only contain the methods that needed to be written by hand.

## The classes

**Address**
Stores the street number, street, city, province and postal code.
- `Province` is an enum inside `Address` with the abbreviations of all the Canadian provinces and territories.
- `isPostalCodeValid` checks that the postal code is 6 characters in the format `CDCDCD`, where C is a letter and D is a digit (ex: `A1B2C3`).
- The postal code only gets saved if it's valid, and it's saved in uppercase. If it's invalid, the constructor sets the fields to `null`.

**Department**
Stores the department id and name.
- The id starts with `D` followed by 2 digits (ex: `D01`, `D02`) and goes up automatically.
- `isDepartmentNameValid` makes sure the name only has letters and spaces.

**Student**
Stores the student id, name, gender, address, department, and the courses they're registered in.
- `Gender` is an enum inside `Student` (`MALE`, `FEMALE`).
- The id starts with `S` followed by 6 digits (ex: `S000001`) and goes up automatically.
- `registerCourse` adds the course to the student, adds the student to the course, and adds an empty (`null`) score for them in every assignment.
- `dropCourse` removes the student and the course from each other, and also removes the student's scores so everyone else's scores stay in the right place.

**Assignment**
Stores the assignment id, name, weight, and the list of scores.
- `calcAssignmentAvg` gets the average score for the assignment.
- `generateRandomScore` gives every student a random score, following the rule from the project instructions.

**Course**
Stores the course id, name, credits, department, assignments, and registered students.
- The id looks like `C-departmentId-courseNumber` (ex: `C-D01-01`).
- `isAssignmentWeightValid` checks that all the assignment weights add up to 100.
- `calcStudentsAverage` calculates each student's weighted final score.
- `displayScores` prints the score table.

**Util** (in the `util` package)
- `toTitleCase` turns a string into title case (ex: `computer SCIENCE` → `Computer Science`).
  All student, department and course names are stored this way.
