public class pattren14 {
    public static void main(String[] args) {
        int n = 3;
        int st = 1;
        int rval = 1;
        for (int row = 1; row <= n; row++) {
            int cval = rval;
            for (int col = 1; col <= st; col++) {
                System.out.print(cval);
                cval++;
            }
            st++;
            rval++;
            System.out.println();
        }
    }
}
