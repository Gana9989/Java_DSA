public class function_Overloading {
    public static void main(String[] args) {
        int a = 5;
        int b = 20;
        product();
    }
    public static void product(int a, int b) {
        System.out.println(a*b);
    }
    public static void product() {
        System.out.println(10*29);
    }
}
