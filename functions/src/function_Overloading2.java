public class function_Overloading2 {
    public static void main(String[] args) {
        printMessage("Gana");
    }
    public static void printMessage(String message) {
        System.out.println("Messsage: " + message);
    }
    public static void printMessage(int number) {
        System.out.println("Number: " + number);
    }
}
