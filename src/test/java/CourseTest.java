import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CourseTest {

    private Student newStudent(String name, Department department) {
        Address address = new Address(1, "A Street", "Montreal", Address.Province.QC, "A1B2C3");
        return new Student(name, Student.Gender.MALE, address, department);
    }

    @Test
    void constructor_idFollowsStyleAndNameIsTitleCase() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming 1", 3, department);
        Assertions.assertTrue(course.getCourseId().matches("C-" + department.getDepartmentId() + "-\\d{2,}"));
        Assertions.assertEquals("Programming 1", course.getCourseName());
    }

    @Test
    void isAssignmentWeightValid_sumIs100_returnsTrue() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("A1", 40);
        course.addAssignment("A2", 60);
        Assertions.assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void isAssignmentWeightValid_sumIsNot100_returnsFalse() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("A1", 40);
        course.addAssignment("A2", 50);
        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void addAssignment_addsNullScoreForEachRegisteredStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        course.registerStudent(newStudent("Ava", department));
        course.registerStudent(newStudent("Ben", department));
        Assertions.assertTrue(course.addAssignment("A1", 100));
        Assertions.assertEquals(2, course.getAssignments().get(0).getScores().size());
    }

    @Test
    void registerStudent_new_addsStudentToBothSides() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = newStudent("Ava", department);
        Assertions.assertTrue(course.registerStudent(student));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
    }

    @Test
    void registerStudent_twice_returnsFalse() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = newStudent("Ava", department);
        course.registerStudent(student);
        Assertions.assertFalse(course.registerStudent(student));
    }

    @Test
    void calcStudentsAverage_returnsWeightedAverages() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("A1", 40);
        course.addAssignment("Exam", 60);
        course.registerStudent(newStudent("Ava", department));
        course.registerStudent(newStudent("Ben", department));
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(0).getScores().set(1, 50);
        course.getAssignments().get(1).getScores().set(1, 100);

        Assertions.assertArrayEquals(new int[]{86, 80}, course.calcStudentsAverage());
    }

    @Test
    void toSimplifiedString_containsBasicInfo() {
        Course course = new Course("Programming", 2.5, new Department("Computer Science"));
        String result = course.toSimplifiedString();
        Assertions.assertTrue(result.contains(course.getCourseId()));
        Assertions.assertTrue(result.contains("Programming"));
        Assertions.assertTrue(result.contains("2.5"));
        Assertions.assertTrue(result.contains("Computer Science"));
    }

    @Test
    void toString_containsStudentAndWeightCheck() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("A1", 100);
        Student student = newStudent("Ava", department);
        course.registerStudent(student);
        String result = course.toString();
        Assertions.assertTrue(result.contains(student.getStudentId()));
        Assertions.assertTrue(result.contains("assignmentWeightValid=true"));
    }
}