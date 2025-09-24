public class function_Overloading_Parameters {
    public static void main(String[] args) {
        System.out.println("Sum = " + add(7,3, 5));
    }
    public static int add(int a, int b) {
        return a + b;
    }
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
}
