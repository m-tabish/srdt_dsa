/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _26 {
    public static void moveHashes(String str) {
        StringBuilder hashes = new StringBuilder();
        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '#') {
                hashes.append('#');
            } else {
                letters.append(str.charAt(i));
            }
        }
        System.out.println(hashes.toString() + letters.toString());
    }

    public static void main(String[] args) {
        String input = "Move#Hash#to#Front";
        moveHashes(input);
    }
}
