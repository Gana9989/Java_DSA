public class pattren12 {
    public static void main(String[] args) {
        int n = 3;
        int sp = 0;
        int st = n;

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= sp; col++) {
                System.out.print(" ");
            }
            int num = n;
            for (int col = 1; col <= st; col++) {
                System.out.print(num);
                num--;
            }
            sp++;
            st--;
            System.out.println();
        }
    }
}
