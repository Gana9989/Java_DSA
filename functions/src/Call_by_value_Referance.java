public class Call_by_value_Referance {
    public static void main(String[] args) {
        int a = 100;
        changeAvalue(a);
        System.out.println(" a = " + a);
    }
    public static void changeAvalue(int a) {
        a = 1000;
    }
}
