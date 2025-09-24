
import java.util.Scanner;

public class first {

    public static void main(String[] args) {
        String name = "Hello world";

        Scanner sc = new Scanner(System.in);
        String nameAsInput = sc.next();
        System.out.println(nameAsInput);
        System.out.println(name);

        sc.close();

    }
}