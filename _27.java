/**
 Name: Mohd Tabish Khan
 Roll: ID: 202310101150006
 Course: B.Tech CSE (DS+AI) - Group 61, 62
*/
public class _27 {
    public static void findSeason(int month) {
        if (month >= 3 && month <= 5) {
            System.out.println("Season: Spring Season");
        } else if (month >= 6 && month <= 8) {
            System.out.println("Season: Summer");
        } else if (month >= 9 && month <= 11) {
            System.out.println("Season: Autumn Season");
        } else if (month == 12 || month == 1 || month == 2) {
            System.out.println("Season: Winter Season");
        } else {
            System.out.println("Invalid Month Entered");
        }
    }

    public static void main(String[] args) {
        int month = 6;
        findSeason(month);
    }
}
