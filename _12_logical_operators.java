public class _12_logical_operators {
    public static void main(String[] args) {
        boolean condition1 = true, condition2 = false;

        boolean andResult = condition1 && condition2; // Logical AND operator
        boolean orResult = condition1 || condition2; // Logical OR operator
        boolean notResult = !condition1; // Logical NOT operator
        boolean xorResult = condition1 ^ condition2; // Logical XOR operator xor = 1,1 = 0, 1,0 = 1, 0,1 = 1, 0,0 = 0

        System.out.println("AND Result: " + andResult);
        System.out.println("OR Result: " + orResult);
        System.out.println("NOT Result: " + notResult);
        System.out.println("XOR Result: " + xorResult);

    }
}
