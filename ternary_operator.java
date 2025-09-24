import java.util.Scanner;

public class ternary_operator {
    public static void main(String[] args) {
        int examScore;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your exam score: ");
        examScore = scanner.nextInt();


        String result = (examScore >= 50) ? "Pass" : "Fail";
        System.out.println("The result is: " + result);
        scanner.close();
    }
}
