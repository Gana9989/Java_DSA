public class pattren16 {
    public static void main(String[] args) {
        int n = 5;
        int rvalue = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(rvalue);
            }
            rvalue++;
            System.out.println();
        }
    }
}
