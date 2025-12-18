import java.util.Random;
import java.util.Scanner;

public class Dice {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void dice(String[] args){
        // Jogo de Dados

        int numDados = 0;
        int total = 0;

        // O num que o usuario vai colocar para girar o dado

        System.out.print("Quantos Dados deseja rolar?: ");
        numDados = scanner.nextInt();

        // Verificar se o numero do usuario > 0

        if (numDados > 0){
            for (int i = 0; i < numDados; i++) {
                int lance = random.nextInt(1, 7);
                System.out.printf("voce lancou: %d\n",lance);
                mostrarDados(lance);
                total += lance;
            }
            System.out.printf("Total e: %d",total);
        }
        else {
            System.out.println("Impossivel prosseguir! Digite um numero maior que 0.");
        }

        scanner.close();
    }
    // Aqui usamos uma pequena ilustracao so para deixar o programa bonito (Ideia retirada da internet)
    static void mostrarDados(int lance){
        String lance1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String lance2 = """
                 -------
                |●      |
                |       |
                |      ●|
                 -------
                """;
        String lance3 = """
                 -------
                |●      |
                |   ●   |
                |      ●|
                 -------
                """;
        String lance4 = """
                 -------
                |●     ●|
                |       |
                |●     ●|
                 -------
                """;
        String lance5 = """
                 -------
                |●     ●|
                |   ●   |
                |●     ●|
                 -------
                """;
        String lance6 = """
                 -------
                |●     ●|
                |●     ●|
                |●     ●|
                 -------
                """;
        switch (lance){
            case 1 -> System.out.print(lance1);
            case 2 -> System.out.print(lance2);
            case 3 -> System.out.print(lance3);
            case 4 -> System.out.print(lance4);
            case 5 -> System.out.print(lance5);
            case 6 -> System.out.print(lance6);
            default -> System.out.println("Lance invalido!");
        }
    }
}