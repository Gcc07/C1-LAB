import java.util.Scanner;

public class Problem3 {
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
        int secret_number = 67;
        boolean is_correct = false;
        while (!is_correct) {
            int user_guess = getIntInput("Guess the number between 1 and 100: ");
            if (user_guess == secret_number) {
                 System.out.println("You got it!");
                is_correct = true;
            }
            else if (user_guess > secret_number) {
                System.out.println("Too high!");
            }
            else {
                System.out.println("Too low!");
            }
        }
    }
}