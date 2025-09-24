package Assignment_Functions;

public class problem3 {
    public static void age (int age) {
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote");
        }
    }
    public static void main(String[] args) {
        age(35);
        age(17);

    }
}
