import java.util.Scanner;

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Student Grade System!");

        System.out.print("Enter the student's name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter number of grades: ");
        int numGrades = scanner.nextInt();

        double[] grades = new double[numGrades];

        System.out.println("Please enter the grades (0-100):");
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Grade " + (i + 1) + ": ");
            grades[i] = scanner.nextDouble();
        }

        double avg = calculateAverage(grades);
        char letterGrade = getLetterGrade(avg);

        System.out.println("\n--- Report ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Average Grade: " + avg);
        System.out.println("Letter Grade: " + letterGrade);

        scanner.close();
    }

    public static double calculateAverage(double[] grades) {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    public static char getLetterGrade(double avg) {
        if (avg >= 90) {
            return 'A';
        } else if (avg >= 80) {
            return 'B';
        } else if (avg >= 70) {
            return 'C';
        } else if (avg >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

}