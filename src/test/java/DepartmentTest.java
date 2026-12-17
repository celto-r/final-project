import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DepartmentTest {

    @Test
    void isDepartmentNameValid_lettersAndSpaces_returnsTrue() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    void isDepartmentNameValid_withDigit_returnsFalse() {
        Assertions.assertFalse(Department.isDepartmentNameValid("Math 101"));
    }

    @Test
    void isDepartmentNameValid_emptyOrNull_returnsFalse() {
        Assertions.assertFalse(Department.isDepartmentNameValid(""));
        Assertions.assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    void constructor_valid_setsIdAndTitleCaseName() {
        Department department = new Department("computer science");
        Assertions.assertTrue(department.getDepartmentId().matches("D\\d{2}"));
        Assertions.assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    void constructor_idsIncreaseAutomatically() {
        Department first = new Department("Math");
        Department second = new Department("Physics");
        int firstId = Integer.parseInt(first.getDepartmentId().substring(1));
        int secondId = Integer.parseInt(second.getDepartmentId().substring(1));
        Assertions.assertEquals(firstId + 1, secondId);
    }

    @Test
    void constructor_invalid_setsFieldsToNull() {
        Department department = new Department("Math 101");
        Assertions.assertNull(department.getDepartmentId());
        Assertions.assertNull(department.getDepartmentName());
    }

    @Test
    void setDepartmentName_valid_updatesInTitleCase() {
        Department department = new Department("Math");
        department.setDepartmentName("applied MATH");
        Assertions.assertEquals("Applied Math", department.getDepartmentName());
    }

    @Test
    void setDepartmentName_invalid_keepsOldName() {
        Department department = new Department("Math");
        department.setDepartmentName("Math123");
        Assertions.assertEquals("Math", department.getDepartmentName());
    }
}