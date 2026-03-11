/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _30 {
    public static String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseString("GLA"));
        System.out.println(reverseString("for"));
        System.out.println(reverseString("a"));
        System.out.println(reverseString("Capgemini"));
    }
}
