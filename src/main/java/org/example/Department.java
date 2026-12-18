package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    String departmentId;
    String departmentName;
    static int nextId = 1;

    /**
     * Checks if the department name is valid or not (a department name should only contain letters or space)
     * @param departmentName the department name to be checked
     * @return true if department name is valid, else false
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        boolean result;
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        } else {
            for (int i = 0; i < departmentName.length(); i++) {
                char ch = departmentName.charAt(i);
                result = Character.isLetter(ch) || Character.isSpaceChar(ch);
                if (!result) {
                    return false;
                }
            }
        }
        return true;
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
