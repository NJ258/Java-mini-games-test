import java.util.Random;
import java.util.Scanner;

public class Rps {
    public static void main(String[] args) {
        // Rock paper scissors game

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choice = {"rock", "paper", "scissor"};
        String playerChoice;
        String compChoice;
        String playAgain = "yes";
        int total = 0;

        do {

            System.out.print("\nEnter your choice (rock,paper,scissor): ");
            playerChoice = scanner.nextLine();

            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissor")) {
                System.out.println("Escolha invalida");
            }

            compChoice = choice[random.nextInt(3)];
            System.out.println("Computer choice: " + compChoice);

            if (playerChoice.equals(compChoice)) {
                System.out.println("Empate");

            } else if (playerChoice.equals("rock") && compChoice.equals("scissor")
                    || playerChoice.equals("paper") && compChoice.equals("rock")
                    || playerChoice.equals("scissor") && compChoice.equals("paper")) {
                System.out.println("you won");
                total ++;
                continue; // se o user colocar algo invalido o programa vai reiniciar!

            } else {
                System.out.println("you lost :(");
            }

            System.out.print("Wanna play again (yes/no)?: ");
            playAgain = scanner.nextLine();

        }while (playAgain.equals("yes"));

        System.out.println("# de vitorias: " + total);
        System.out.println("Byeeee");

        scanner.close();
    }
}