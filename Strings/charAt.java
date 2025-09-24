public class charAt {
    public static void printLetters(String name) {
        for (int i = 0; i < name.length(); i++) {
            System.out.print(name.charAt(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String name = "Gana Sai";

        // System.out.println(name.charAt(0));
        // System.out.println(name.charAt(1));
        // System.out.println(name.charAt(2));
        // System.out.println(name.charAt(3));
        // System.out.println(name.charAt(4));
        // System.out.println(name.charAt(5));
        // System.out.println(name.charAt(6));
        // System.out.println(name.charAt(7));
        printLetters(name);
    }
}