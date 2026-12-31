import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        var levels = new int[] {10, 20, 50, 80, 90, 100};
        var levelsName = new String[] {"Iron", "Bronze", "Silver", "Gold", "Diamond", "Legendary"};

        var scanner = new Scanner(System.in);
        System.out.println("How many victories have you had?");
        int victories = scanner.nextInt();
        System.out.println("How many defeats have you had?");
        int defeats = scanner.nextInt();

        int balance = rank(victories, defeats);
        String level = levelDefine(levels, levelsName, balance);

        System.out.printf("The Hero has a balance of %d and is at level %s.\n",balance, level);

        scanner.close();
    }

    static String levelDefine(int[] levels, String[] levelsName, int balance) {
        for (int i = 0;i < levels.length;i++) {
            if (balance <= levels[i]) {
                return levelsName[i];
            }
        }
        return "Immortal";
    }

    static int rank(int victories, int defeats) {
        return victories - defeats;
    }
}