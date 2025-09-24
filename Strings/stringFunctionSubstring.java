public class stringFunctionSubstring {
    public static String substring(String str,int si, int ei)  {
        String subString = "";

        for (int i = si; i < ei; i++) {
            subString += str.charAt(i);
        }
        return subString;
    }
    public static void main(String[] args) {
        // Substring - it is similer to slicing in python
        String str = "HelloWorld";

        System.out.println(str.substring(0, 5));
        // System.out.println(substring(str, 1, 4));
    }
}
// There is no need to use function just use substring method of String class