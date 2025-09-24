import java.util.Scanner;

public class palindrome {
    public static boolean isPalindrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {
            int n = str.length();
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                //Not a palindrome
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input string: ");
        String str = sc.nextLine();
        str = str.toLowerCase();

        if (isPalindrome(str) == true) {
            System.out.println(str + " is a palindrome..");
        } else {
            System.out.println(str + " is not a palindrome....../");
        }
        sc.close();
    }
}
