package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    @Getter
    private static int nextId = 1;

    /**
     * creates an assignment with an automatically generated id and an empty list of scores
     *
     * @param assignmentName the name of the assignment
     * @param weight         the weight of the assignment in the course (out of 100)
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average score of the assignment, ignoring null scores
     *
     * @return the average score, or 0 if there are no scores
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return (double) sum / count;
    }

    /**
     * generates a random score for every student in the assignment
     * a random number in [0, 10] decides the range of the score:
     * 0 gives [0, 60), 1-2 give [60, 70), 3-4 give [70, 80),
     * 5-8 give [80, 90), and 9-10 give [90, 100]
     */
    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;
            if (number == 0) {
                score = random.nextInt(60);
            } else if (number <= 2) {
                score = 60 + random.nextInt(10);
            } else if (number <= 4) {
                score = 70 + random.nextInt(10);
            } else if (number <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }
            scores.set(i, score);
        }
    }

    /**
     * converts the assignment to a string with its id, name and weight
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}

