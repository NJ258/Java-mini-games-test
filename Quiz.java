import java.util.Scanner;
 public class Quiz {
    public static void ne(String[] args){

        //Quiz game

        // reposta 4.,2.,2.

        Scanner scanner = new Scanner(System.in);

        //questoes []

        String[] questoes = {"Qual e a capital de moz",
                             "Quantos lados tem um triangulo",
                             "Qual dos animais e mamifero"};

        //opocoe  [][]

        String[][] opcoes = {{"1. Canada","2. Nampula","3. Ilha de moz","4. Mocambique"},
                             {"1. 2","2. 3","3. 4","4. 5"},
                             {"1. Tubarao","2. Golfinho","3. Pinguim","4. Cobra"}};
        //variavel

        int[] resposta = {4, 2, 2};
        int total = 0;
        int guess;

        //msg de entrada
        System.out.println("**********************");
        System.out.println("Bem vindo ao Quiz game");
        System.out.println("**********************");
        //loop das questoes

        for (int i = 0; i < questoes.length; i++) {
            System.out.println(questoes[i]);

            for (String op : opcoes[i]){
                System.out.println(op + " ");
            }
            System.out.print("Escolha uma opcao: ");
            guess = scanner.nextInt();

            if (guess == resposta[i]){
                System.out.println("\n*****************");
                System.out.println("Resposta correta!");
                System.out.println("*****************\n");
                total ++;// se a resposta estiver correta aumentamos vamos adicionar a respota por 1.
            }
            else {
                System.out.println("*******************");
                System.out.println("Tente novamente :(");
                System.out.println("*******************");
            }
        }
        System.out.print("Voce acertou: " + total);

        scanner.close();

    }
}
