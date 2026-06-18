import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class GAME1 {
    // Player monsters
    static ArrayList<String> playerNames = new ArrayList<>();
    static ArrayList<Integer> playerHP = new ArrayList<>();
    static ArrayList<Integer> playerAttack = new ArrayList<>();

    // Enemy monsters
    static String[] enemyNames = {"Goblin", "Fire Dragon", "Rock Golem"};
    static int[] enemyHP = {50, 80, 100};
    static int[] enemyAttack = {10, 15, 8};

    // Current game state
    static int playerHealth, enemyHealth, playerAtk, enemyAtk;
    static String player, enemy;

    public static void main(String[] args) {

        // ---------------- ADD PLAYER MONSTERS ----------------
        playerNames.add("Thunder Wolf");
        playerHP.add(60);
        playerAttack.add(12);

        playerNames.add("Ice Spirit");
        playerHP.add(70);
        playerAttack.add(10);

        playerNames.add("Shadow Panther");
        playerHP.add(55);
        playerAttack.add(14);

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // ---------------- DISPLAY MONSTER LIST ----------------
        System.out.println("Choose your Monster:");
        for (int i = 0; i < playerNames.size(); i++) {
            System.out.println((i + 1) + ". " + playerNames.get(i) +
                    " (HP: " + playerHP.get(i) + ", ATK: " + playerAttack.get(i) + ")");
        }
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt() - 1;
        player = playerNames.get(choice);
        playerHealth = playerHP.get(choice);
        playerAtk = playerAttack.get(choice);
        int enemyIndex = random.nextInt(enemyNames.length);
        enemy = enemyNames[enemyIndex];
        enemyHealth = enemyHP[enemyIndex];
        enemyAtk = enemyAttack[enemyIndex];
        System.out.println("\nYou chose: " + player);
        System.out.println("A wild " + enemy + " appears!");
        System.out.println("\n--- Battle Begins ---\n");
        while (playerHealth > 0 && enemyHealth > 0) {
            System.out.println(player + " hits " + enemy + " for " + playerAtk + " damage.");
            enemyHealth -= playerAtk;
            if (enemyHealth <= 0) {
                System.out.println(enemy + " HP: 0");
                System.out.println("\n" + enemy + " is defeated!");
                System.out.println("YOU WIN!");
                break;
            }
            System.out.println(enemy + " HP: " + enemyHealth);
            System.out.println(enemy + " hits back for " + enemyAtk + " damage.");
            playerHealth -= enemyAtk;
            if (playerHealth <= 0) {
                System.out.println(player + " HP: 0");
                System.out.println("\nYou have been defeated!");
                break;
            }
            System.out.println(player + " HP: " + playerHealth);
            System.out.println("---------------------------");
        }
    }
}