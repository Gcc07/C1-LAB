import java.util.Scanner;

public class Problem2 {
    public static Scanner scanner = new Scanner(System.in);
    
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    
    public static void main(String[] args) {
        int test_1 = getIntInput("Enter first test score: ");
        int test_2 = getIntInput("Enter second test score: ");
        int test_3 = getIntInput("Enter third test score: ");
        double average = (test_1 + test_2 + test_3) / 3.0;
        String letter_grade = "A";
        if (average >= 90.0) {
            letter_grade = "A";
        } 
        else if (average < 90.0 && average >= 80.0) {
            letter_grade = "B";
        } 
        else if (average < 80.0 && average >= 70.0) {
            letter_grade = "C";
        } 
        else if (average < 70.0 && average >= 60.0) {
            letter_grade = "D";
        } 
        else if (average < 60.0 && average >= 50.0) {
            letter_grade = "D";
        } 
        else if (average < 60.0) {
            letter_grade = "F";
        }
        System.out.println("Your average is: " + Math.round(average * 100)/100.0);
        System.out.println("Your letter grade is: " + letter_grade);
    }
}