import java.util.ArrayList;

public class StudentScores {

    public static void main(String[] args) {

        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(85);
        scores.add(90);
        scores.add(78);
        scores.add(95);
        scores.add(88);

        int sum = 0;
        int highest = scores.get(0);
        int lowest = scores.get(0);

        for (int score : scores) {
            sum += score;

            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }
        }

        double average = (double) sum / scores.size();

        System.out.println("Student Scores: " + scores);
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
    }
}