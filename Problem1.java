import java.util.Scanner;

public class Problem1 {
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
        int fahrenheit = getIntInput("Enter temperature in Fahrenheit: ");
        double celsius = (fahrenheit -32) * 5/9.0;
        System.out.println(fahrenheit + " in Celsius: " + Math.round(celsius * 100)/100.0);
    }
}