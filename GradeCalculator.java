import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        int subjects = 5;
        int total = 0;

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        int[] marks = new int[subjects];

        for(int i = 0; i < subjects; i++) {

            System.out.print("Enter marks for subject "
                    + (i + 1) + ": ");

            marks[i] = sc.nextInt();

            total += marks[i];
        }

        double average = total / (double) subjects;
        double percentage = average;

        char grade;

        if(percentage >= 90) {
            grade = 'A';
        }
        else if(percentage >= 75) {
            grade = 'B';
        }
        else if(percentage >= 50) {
            grade = 'C';
        }
        else {
            grade = 'F';
        }

        System.out.println("\n----- RESULT -----");
        System.out.println("Student Name : " + studentName);
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);

        if(grade == 'F') {
            System.out.println("Status       : FAIL");
        } else {
            System.out.println("Status       : PASS");
        }

        sc.close();
    }
}