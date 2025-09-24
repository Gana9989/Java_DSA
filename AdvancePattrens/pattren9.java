public class pattren9 {
    public static void main(String[] args) {
        int n = 5;
        int st = 1;
        int rowval = 1;

        for (int rows = 1; rows <= n; rows++) {
            for (int col = 1; col <= st; col++) {
                System.out.print(rowval);
            }
            st++;
            rowval++;
            System.out.println();
        }
    }
}
