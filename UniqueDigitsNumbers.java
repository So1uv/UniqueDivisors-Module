public class UniqueDigitsNumbers {
    public static void main(String[] args) {
        int count = 0;
        int divisor = 12345;

        for (int number = 10234567; number <= 98765432; number++) {
            if (number % divisor == 0 && hasUniqueDigits(number)) {
                System.out.println(number);
                count++;
            }
        }

        System.out.println("\nВсего чисел: " + count);
    }

    public static boolean hasUniqueDigits(int number) {
        boolean[] digits = new boolean[10];

        while (number > 0) {
            int digit = number % 10;
            if (digits[digit]) {
                return false;
            }
            digits[digit] = true;
            number /= 10;
        }

        return true;
    }
}