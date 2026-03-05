// 2.Pythagorean Triplets:
// Problem: Generate all Pythagorean triplets with values smaller than a given limit.
// Input: limit = 20
// Output:
// 3 4 5
// 8 6 10
// 5 12 13
// 15 8 17
// 12 16 20
// Explanation: The triplets satisfy the condition a² + b² = c², where a, b, and c are integers.
public class _2 {
    public static void main(String[] args) {
        int m = 20, n = 1;
        for (int i = 1; i <= m; i++) {
            double c_squared = 0;
            int c = 0;
            for (int j = i; j <= m; j++) {
                c_squared = Math.pow(i, 2) + Math.pow(j, 2);
                c = (int) Math.sqrt(c_squared);


                if (c * c == (int) c_squared && c <= m) {
                    System.out.printf("%d %d %d", i, j, c);
                    System.out.println();
                } ;
            }
        }
    }
}
