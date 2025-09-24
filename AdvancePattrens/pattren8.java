public class pattren8 {
    public static void main(String[] args) {
        int n = 5;
        int st = 1;
        for (int rows = 1; rows <= n; rows++) {
            int cval = 1;
            for (int col = 1; col <= st; col++) {
                System.out.print(cval);
                cval++;
            }
            st+=1;
            System.out.println();
        }
    }
}
