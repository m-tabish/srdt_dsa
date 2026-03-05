// Check if a Number is Prime:
// Problem: Write a function to check if a given number is prime.
// Input: Number: 29
// Output: True
// Explanation: 29 is a prime number.

class _1 {

    public static void main(String[] args) {
        int n = 29;

        if (n == 1 || n == 2)
            System.out.printf("True", n);

        int count = 0;
        for (int i = 3; i < n / 2; i++) {
            if (n % i == 0) {
                count++;
                break;
            }

        }
        System.out.println(count == 0 ? "True" : "False");

    }
}
