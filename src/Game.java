import java.util.Random;
import java.util.Scanner;

public class Game {
    static int round = 1;
    boolean gameIsActive = true;
    int computerChoice;
    String playerChoice;
    String strikeBack;
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    
    void playGame () {
        buildGameHeader();

        Fighter userObject = buildUserFighter();
        System.out.println(userObject);
        Fighter computerObject = buildComputerFighter();
        System.out.println(computerObject);

        playRound(computerObject, userObject);

    }

    // 2. Take turn and attack the other user
    void playRound(Fighter computer, Fighter user) {
        while (gameIsActive) {
            if (isUserTurn()) {
                // User Attacks
                if (user.isAlive()) {
                    strikeBack = askUserToAttack();
                    if (strikeBack.equals("y")) {
                        System.out.println("Round: " + round);
                        decrementHealth(user, computer);
                        showBattleResult(user, computer);
                        round ++;
                    }
                    else {endGame(user.health, computer.health); gameIsActive = false;}
                }
                else {
                    System.out.println("\n========================");
                    System.out.println("GAME OVER! You died!");
                    System.out.println("========================");
                    gameIsActive = false;
                }
            }
            else {
                // Computer Attacks
                if (computer.isAlive()) {
                    System.out.println("\n========================");
                    System.out.println("Round: " + round);
                    decrementHealth(computer, user);
                    showBattleResult(computer, user);
                    round ++;
                }
                else {
                    System.out.println("\n========================");
                    System.out.println("You Won! Computer has died!");
                    System.out.println("========================");
                    gameIsActive = false;

                }
            }

        }

    }
    void buildGameHeader() {
        System.out.println("=======================");
        System.out.println("     Warrior Game");
        System.out.println("=======================");
    }

    boolean isUserTurn () {
        return round % 2 == 0;
    }

    String askUserToAttack() {
        System.out.println("\n========================");
        System.out.print("*** Would you like to strike back? (y,n)**: ");
        return scanner.next();
    }

    void endGame(int userHealth, int computerHealth){
        if (userHealth > computerHealth) {
            System.out.println("\n========================");
            System.out.println("You WON!!");
            System.out.println("You have ended the game! Thank you for playing!");
        }
        else {
            System.out.println("\n========================");
            System.out.println("You Lost!!");
            System.out.println("You have ended the game! Thank you for playing!");
        }
    }

    Fighter buildUserFighter() {
        System.out.print("\nPlease choose a player (Warrior, Archer, Mage): ");
        playerChoice = scanner.next();
        System.out.println("Your player: ");
        return switch (playerChoice.toLowerCase()) {
            case "warrior" -> fighterFactory(1, "User");
            case "archer" -> fighterFactory(2, "User");
            case "mage" ->  fighterFactory(3,"User");
            default -> throw new IllegalArgumentException("Invalid choice:" + playerChoice);
        };
    }

    Fighter buildComputerFighter() {
        computerChoice = random.nextInt(1,4);
        System.out.println("\nComputer: ");
        return  fighterFactory(computerChoice, "Computer");
    }

    Fighter fighterFactory(int choice, String name) {
        return switch (choice){
            case 1 -> new Warrior(name, 100, 18, 8);
            case 2 -> new Archer(name, 90, 20, 20);
            case 3 -> new Mage(name, 75, 22, 3);
            default -> throw new IllegalArgumentException("Invalid choice: " + choice);
        };
    }

    // 3. Decrement player health
    void decrementHealth(Fighter attacker, Fighter defender) {
        defender.health = (defender.health - (attacker.attackPower - defender.defense));
    }

    // 4. Show Battle Results
    void showBattleResult(Fighter attacker, Fighter defender) {
        System.out.println(attacker.name + " attacked " + defender.name);
        System.out.println("Damage dealt: " + (attacker.attackPower - defender.defense));
        System.out.println(defender.name + " health is now " + defender.health);
    }

}
