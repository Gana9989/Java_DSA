public class pattren13 {
    public static void main(String[] args) {
        int n = 3;
        int st = n;
        int rval = n;


        for (int rows = 1; rows <= n; rows++) {
            int cval = rval;
            for (int col = 1; col <= st; col++) {
                System.out.print(cval);
                cval--;
            }
            st--;
            rval--;
            System.out.println();
        }
    }
}
