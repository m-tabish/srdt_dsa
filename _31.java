/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
import java.util.Arrays;

public class _31 {
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        return Arrays.equals(sArr, tArr);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));
        System.out.println(isAnagram("rat", "car"));
        System.out.println(isAnagram("listen", "silent"));
    }
}
