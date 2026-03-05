// 4.Problem Statement –
// Write a function to solve the following equation a³ + a²b + 2a²b + 2ab² + ab² + b³.
// Write a program to accept three values in order of a, b and c and get the result of the above
// equation.

import java.util.Scanner;

public class _4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.close();

        System.out.println(Math.pow(a, 3) + (a * a * b) + (2 * a * a * b) + (2 * a * b * b)
                + (a * b) + Math.pow(b, 3));
    }
}
