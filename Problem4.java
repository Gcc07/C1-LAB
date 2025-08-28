import java.util.Scanner;

public class Problem4 {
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
        /** I found out how to do string arrays here. https://www.javastring.net/java/string/java-string-array */
        int score = 0;

        String[] question_1 = new String[ ]{"What is Gabe's last name? ", "Cardenas"};
        String[] question_2 = new String[ ]{"Who is Dwayne the ____ Johnson? ", "Rock"};
        String[] question_3 = new String[ ]{"What is the color of the sky? ", "Blue"};
        
        String answer = getInput(question_1[0] + "");
        if (answer.equals( question_1[1] )) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.println("Wrong!");
        }
                
        answer = getInput(question_2[0] + "");
        if (answer.equals(question_2[1])) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.println("Wrong!");
        }

        answer = getInput(question_3[0] + "");
        if (answer.equals(question_3[1])) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.println("Wrong!");
        }
        
        String extra_comment;

        if (score == 3) {
            extra_comment = " - Perfect!";
        }
        else {
            extra_comment = "";
        }
        System.out.println("Final Score: "+score+"/3" + extra_comment);
    }
}