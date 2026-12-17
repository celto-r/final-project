package org.example;

public class Main {
    public static void main(String[] args) {
        Department cs = new Department("computer science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "h3a1b2");
        Student naruto = new Student("naruto uzumaki", Student.Gender.MALE, address, cs);
        Student sasuke = new Student("sasuke uchiha", Student.Gender.MALE, address, cs);
        Course programming = new Course("programming 1", 3, cs);
        programming.addAssignment("Assignment01", 30);
        programming.addAssignment("Exam01", 70);
        programming.registerStudent(naruto);
        programming.registerStudent(sasuke);
        programming.generateScores();
        programming.displayScores();
    }
}