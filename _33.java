/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _33 {
    public static char firstNonRepeated(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }
        return '\0'; // Return null character if not found
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeated("swiss"));
    }
}
