//Swastick Sysmbol
public class pattren19 {
    public static void main(String[] args) {
        int n = 7;
        int mid = (n/2) + 1;

        for (int rows = 1; rows <= n; rows++) {
            for (int col = 1; col <= n; col++) {
                if (rows == mid || col == mid || rows == 1 && col < mid || rows == n && col > mid || col == n && rows < mid || col == 1 && rows > mid) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
