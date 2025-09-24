public class pattren11 {
    public static void main(String[] args) {
        int n = 3;
        int sp = n - 1;
        int st = 1;

        for (int row = 1; row <= n; row++) {
            for(int col = 1; col <= sp; col++) {
                System.out.print(" ");
            }
            int num = 1;
            for (int col = 1; col <= st; col++) {
                System.out.print(num);
                num++;
            }
            sp--;
            st++;
            System.out.println();
        }
    }
}
