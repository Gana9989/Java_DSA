public class Sum_of_digits {
    public static void main(String[] args) {
        /*
            Sum of digits
            input: 123
            sample output: 6
          
         */
        // int num = 123;
        // int sum = 0;

        // int lastDigit = num % 10; // 3
        // sum += lastDigit; // sum = 3

        // num = num / 10; // num = 12
        // lastDigit = num % 10; // 2
        // sum += lastDigit; // sum = 5

        // num = num / 10; // num = 1
        // lastDigit = num % 10; // 1
        // sum += lastDigit; // sum = 6

                 //(or) 
        int num = 1234;
        int sum = 0;
        int lastDigit;

        while (num > 0) {
            lastDigit = num % 10;
            sum += lastDigit;
            num = num / 10;
        }
        System.out.println("The sum of digits is: " + sum);



    }
}
