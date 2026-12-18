package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.StringJoiner;

@Setter
@Getter
@EqualsAndHashCode
public class Assignment {
    String assignmentId;
    String assignmentName;
    public double weight;
    public List<Integer> scores;
    static int nextId;

    /*
    Added constructor (not explicitly mentioned in instructions) to auto-generate
    assignmentId from nextId and initialize fields cleanly.
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score for the assignment
     * @return the average score
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }

    /**
     * Generates random scores for all students in an assignment
     */
    public void generateRandomScore() {
        if (scores == null) {
            return;
        }
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(11);
            int score;
            if (num == 0) {
                score = random.nextInt(0, 60);
            } else if (num < 3) {
                score = random.nextInt(60, 70);
            } else if (num < 5) {
                score = random.nextInt(70, 80);
            } else if (num < 9) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Assignment.class.getSimpleName() + "[", "]")
                .add("assignmentId='" + assignmentId + "'")
                .add("assignmentName='" + assignmentName + "'")
                .add("weight=" + weight)
                .toString();
    }
}
