
public class pattren4 {
    public static void main(String[] args) {
        int n = 5;
        int sp = 0;
        int st = n;
        for (int rows = 1; rows <= n; rows++) {
            for (int col = 1; col <= sp; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= st; col++) {
                System.out.print("*");
            }
            sp += 1;
            st -= 1;
            System.out.println();
        }

    }
}
