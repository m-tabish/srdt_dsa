/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _28 {
    public static int countingValleys(int steps, String path) {
        int level = 0;
        int valleys = 0;
        for (int i = 0; i < steps; i++) {
            if (path.charAt(i) == 'U') {
                level++;
                if (level == 0) {
                    valleys++;
                }
            } else if (path.charAt(i) == 'D') {
                level--;
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        int steps = 8;
        String path = "UDDDUDUU";
        System.out.println(countingValleys(steps, path));
    }
}
