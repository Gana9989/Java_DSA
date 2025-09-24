//Find maximum and minimum of the given three numbers
package Assignment_Functions;

public class problem1 {
    public static void maximum (int x, int y, int z) {
        if (x >= y && x >= z) {
            System.out.println(" x = " + x + " is maximum");
        } else if (y >= x && y >= z) {
            System.out.println(" y = " + y + " is maximum");
        } else {
            System.out.println(" z = " + z + " is maximum");
        }
    }
    public static void minimum (int x, int y, int z) {
        if (x <= y && x <= z) {
            System.out.println(" x = " + x + " is minimum");
        } else if (y <= x && y <= z) {
            System.out.println(" y = " + y + " is minimum");
        } else {
            System.out.println(" z = " + z + " is minimum");
        }
    }
    public static void main(String[] args) {
        int x = 100;
        int y = 200;
        int z = 25;

        maximum(x,y,z);
        minimum(x,y,z);
    }
}
