public class ternary_operators {
    public static void main(String[] args) {
        int a = 100, b = 200, c = 300;
        
        // String largest = "";
        // largest = (a >= b && a >= c) ? "a is largest" : (b >= a && b >= c) ? "b is largest" : (c >= a && c >= b) ? "c is largest" : "All are equal";
        // System.out.println(largest);

        // or
        System.out.println((a >= b && a >= c) ? "a is largest" : (b >= a && b >= c) ? "b is largest" : (c >= a && c >= b) ? "c is largest" : "All are equal");
    }
}
