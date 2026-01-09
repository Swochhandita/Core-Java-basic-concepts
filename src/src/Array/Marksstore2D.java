package src.Array;

public class Marksstore2D {
public static void main(String[] args) {
    String[] students = {"Hari Karki", "Ram Khanal"};
    String[] subjects = {"s1", "s2", "s3", "s4", "s5"};
    
    int[][] marks = {
        {90, 80, 90, 80, 80},  // Hari
        {80, 76, 66, 89, 91}   // Ram
    };

    System.out.println("Student\t\tS1\tS2\tS3\tS4\tS5\tTotal\tPercent\t\tRemarks");
    System.out.println("------------------------------------------------------------------------------------------------");

    for (int i = 0; i < students.length; i++) {
        int total = 0;
        double percentage;
        String remarks = "";

        System.out.print(students[i] + "\t");

        for (int j = 0; j < marks[i].length; j++) {
            System.out.print(marks[i][j] + "\t");
            total += marks[i][j];
        }

        percentage = (double) total / marks[i].length;

        // Grading system
        if (percentage >= 80) {
            remarks = "Distinction";
        } else if (percentage >= 70) {
            remarks = "First Div";
        } else if (percentage >= 60) {
            remarks = "Second Div";
        } else if (percentage >= 40) {
            remarks = "Third Div";
        } else {
            remarks = "Fail";
        }

        System.out.print(total + "\t");
        System.out.printf("%.2f%%\t", percentage);
        System.out.println("\t"+remarks);
    }
}
}
