import java.util.*;
public class switch_statement {
    public static void main(String[] args) {
        int marks;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        marks = sc.nextInt();

        switch (marks) {
            case 90:
                System.out.println("Grade A+");
                break;
            case 80:
                System.out.println("Grade A");
                break;
            case 70:
                System.out.println();
                break;
            case 60:
                System.out.println("Grade B");
                break;
            case 50:
                System.out.println("Grade C");
                break;
            case 40:
                System.out.println("Grade D");
                break;
            default:
                System.out.println("Failed");
        }
        sc.close();

    }
}
