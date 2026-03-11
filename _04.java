/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _04 {
    public static double solve(double a, double b) {
        return (a * a * a) + (a * a * b) + (2 * a * a * b) + (2 * a * b * b) + (a * b * b)
                + (b * b * b);
    }

    public static void main(String[] args) {
        double a = 1, b = 2;
        System.out.println(solve(a, b));
    }
}
