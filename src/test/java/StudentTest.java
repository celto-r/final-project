import org.example.Address;
import org.example.Assignment;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StudentTest {

    private Student newStudent(String name, Department department) {
        Address address = new Address(1, "A Street", "Montreal", Address.Province.QC, "A1B2C3");
        return new Student(name, Student.Gender.MALE, address, department);
    }

    @Test
    void constructor_setsIdTitleCaseNameAndEmptyCourses() {
        Student student = newStudent("naruto UZUMAKI", new Department("Computer Science"));
        Assertions.assertTrue(student.getStudentId().matches("S\\d{6}"));
        Assertions.assertEquals("Naruto Uzumaki", student.getStudentName());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    void registerCourse_new_addsToBothSidesAndAddsNullScores() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("A1", 50);
        course.addAssignment("A2", 50);
        Student student = newStudent("Naruto Uzumaki", department);

        Assertions.assertTrue(student.registerCourse(course));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        for (Assignment assignment : course.getAssignments()) {
            Assertions.assertEquals(1, assignment.getScores().size());
            Assertions.assertNull(assignment.getScores().get(0));
        }
    }

    @Test
    void registerCourse_alreadyRegistered_returnsFalse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = newStudent("Naruto Uzumaki", department);
        student.registerCourse(course);
        Assertions.assertFalse(student.registerCourse(course));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void dropCourse_registered_removesFromBothSidesAndKeepsScoresLinedUp() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("A1", 100);
        Student naruto = newStudent("Naruto Uzumaki", department);
        Student sasuke = newStudent("Sasuke Uchiha", department);
        naruto.registerCourse(course);
        sasuke.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 70);
        course.getAssignments().get(0).getScores().set(1, 90);

        Assertions.assertTrue(naruto.dropCourse(course));
        Assertions.assertFalse(naruto.getRegisteredCourses().contains(course));
        Assertions.assertFalse(course.getRegisteredStudents().contains(naruto));
        Assertions.assertEquals(90, course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void dropCourse_notRegistered_returnsFalse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Assertions.assertFalse(newStudent("Naruto Uzumaki", department).dropCourse(course));
    }

    @Test
    void setStudentName_convertsToTitleCase() {
        Student student = newStudent("Naruto Uzumaki", new Department("Computer Science"));
        student.setStudentName("sasuke UCHIHA");
        Assertions.assertEquals("Sasuke Uchiha", student.getStudentName());
    }

    @Test
    void toSimplifiedString_containsIdNameAndDepartment() {
        Student student = newStudent("Naruto Uzumaki", new Department("Computer Science"));
        String result = student.toSimplifiedString();
        Assertions.assertTrue(result.contains(student.getStudentId()));
        Assertions.assertTrue(result.contains("Naruto Uzumaki"));
        Assertions.assertTrue(result.contains("Computer Science"));
    }

    @Test
    void toString_containsRegisteredCourse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = newStudent("Naruto Uzumaki", department);
        student.registerCourse(course);
        Assertions.assertTrue(student.toString().contains(course.getCourseId()));
    }
}