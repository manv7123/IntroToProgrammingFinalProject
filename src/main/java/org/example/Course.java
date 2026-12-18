package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.List;
import java.util.StringJoiner;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    public String courseId;
    private String courseName;
    public double credits;
    public Department department;
    public List<Assignment> assignments;
    public List<Integer> finalScores;
    public List<Student> registeredStudents;
    private static int nextId = 1;

    /**
     * Checks if the sum of weights of all assignments of that course equals to 100%
     * @return true if the sum of weights is 100%, otherwise false
     */
    public boolean isAssignmentWeightValid() {
        if (assignments == null){
            return false;
        }
        double sum = 0;
        for (Assignment a : assignments) {
            if (a == null) {
                continue;
            }
            sum = sum + a.getWeight();
        }
        return Math.abs(sum - 100) < 0.001;
    }

    /**
     * Adds a student to the student list of the course; assignment and finalScores are set to null
     * @param student the student to be registered
     * @return true if student has been registered, otherwise false(student was already a student)
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment a : assignments) {
            a.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average score of students
     * @return the weighted average score of students
     */
    public int[] calcStudentsAverage() {
        if (registeredStudents == null || registeredStudents.isEmpty()) {
            return new int[0];
        }
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            if (assignments == null || assignments.isEmpty()) {
                averages[i] = 0;
                continue;
            }
            double weightedSum = 0.0;
            double totalWeight = 0.0;
            for (Assignment assignment : assignments) {
                if (assignment == null || assignment.scores == null || i >= assignment.scores.size()) {
                    continue;
                }
                Integer score = assignment.scores.get(i);
                if (score != null) {
                    weightedSum += score * assignment.weight;
                    totalWeight += assignment.weight;
                }
            }
            averages[i] = totalWeight == 0.0 ? 0 : (int) Math.round(weightedSum / totalWeight);
        }
        return averages;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return true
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
     * Generates random scores for each assignment and student, and calculates the
     * final score for each student
     */
    public void generateScores() {
        if (assignments != null) {
            for (Assignment assignment : assignments) {
                if (assignment != null) {
                    assignment.generateRandomScore();
                }
            }
        }
        int[] averages = calcStudentsAverage();
        if (averages == null) {
            return;
        }
        if (finalScores == null) {
            finalScores = new java.util.ArrayList<>();
        }
        for (int i = 0; i < averages.length; i++) {
            if (i < finalScores.size()) {
                finalScores.set(i, averages[i]);
            } else {
                finalScores.add(averages[i]);
            }
        }
    }


    /**
     * Displays the scores of a course in a table, with the assignment averages and student weighted average
     */
    public void displayScores() {
        // Heading
        System.out.printf("Course: %s (%s)\n", courseName, courseId);
        // Evaluations
        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");
        // Students
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%15d", assignment.getScores().get(i));
            }
            System.out.printf("%15d\n", finalScores.get(i));
        }
        // Average
        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", (int) assignment.calcAssignmentAvg());
        }
    }

    /**
     * Converts a course to a simple string with only the courseId, courseName, credits, and departmentName
     *
     * @return string with only the courseId, courseName, credits, and departmentName
     */
    public String toSimplifiedString() {
        return new StringJoiner(", ", Course.class.getSimpleName() + "[", "]")
                .add("department=" + department.getDepartmentName())
                .add("credits=" + credits)
                .add("courseName='" + courseName + "'")
                .add("courseId='" + courseId + "'")
                .toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits='").append(credits).append('\'');
        sb.append(", department=").append(department.getDepartmentName()).append('\'');
        sb.append(", assignments=").append(assignments).append('\'');
        sb.append(", registeredStudents=");
        if (registeredStudents == null) {
            sb.append("null");
        } else {
            sb.append('[');
            for (int i = 0; i < registeredStudents.size(); i++) {
                Student s = registeredStudents.get(i);
                if (i > 0) sb.append(", ");
                sb.append(s != null ? s.toSimplifiedString() : "null");
            }
            sb.append(']');
        }
        sb.append(", isAssignmentWeightValid=").append(isAssignmentWeightValid());
        sb.append('}');
        return sb.toString();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public void setCourseId(String courseId) {
        this.courseId = String.format("C-%d-%d", department.departmentId, nextId++);
    }
}
