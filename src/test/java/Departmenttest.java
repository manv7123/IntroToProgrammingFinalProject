import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Departmenttest {

    @Test
    void testdisDepartmentNameValid_twoWordsWithSpace() {
        String departmentName = "Fire Dept";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testdisDepartmentNameValid_twoWordsNoSpace() {
        String departmentName = "FireDept";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testdisDepartmentNameValid_null() {
        String departmentName = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testdisDepartmentNameValid_blank() {
        String departmentName = "  ";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testdisDepartmentNameValid_numbers() {
        String departmentName = "Fire Dept2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        Assertions.assertEquals(expected, result);
    }
}
