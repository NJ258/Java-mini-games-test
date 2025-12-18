import java.util.Scanner;

public class Bank {
    static Scanner scanner = new Scanner(System.in);

    public  static void main(String[] args){

        //Mini programa de banco

    
        double Saldo = 10000;
        boolean afuncionar = true;
        int choice = 0;

        while (afuncionar){
            System.out.println("\n*****************");
            System.out.println("PROGRAMA DE BANCO");
            System.out.println("*****************\n");

            // Mostrar opcoes ao usuario

            System.out.println("\n*****************");
            System.out.println("Escolha uma das opcoes: ");
            System.out.println("1 - Verificar Saldo");
            System.out.println("2 - Fazer Deposito");
            System.out.println("3 - Efectuar Levantamento");
            System.out.println("4 - SAIR");
            System.out.println("*****************\n");

            // armazenar e processar a escolha do usuario

            System.out.print("Escolha uma das opcoes: ");
            choice = scanner.nextInt();

            switch (choice){
                case 1 -> mostrarSaldo(Saldo);
                case 2 -> Saldo += deposito();
                case 3 -> Saldo -= levantamento(Saldo);
                case 4 -> afuncionar = false;
                default -> System.out.println("Opcao invalida tente novamente!");
            }
        }
        System.out.println("\nVolte sempre!");

        scanner.close();
    }
    static void mostrarSaldo(double Saldo){
        System.out.println("*****************");
        System.out.printf("O teu saldo e: %,.2fmt\n",Saldo);
    }
    static double deposito(){
        double valor;

        System.out.print("Quanto deseja depositar?: ");
        valor = scanner.nextDouble();

        if (valor < 0){
            System.out.println("Nao e possivel fazer o deposito desse valor :(");
            return 0;
        }
        else {
            return valor;
        }
    }
    static double levantamento(double Saldo){
        double lev;

        System.out.print("Digite o valor de levantamento: ");
        lev = scanner.nextDouble();

        if (lev > Saldo){
            System.out.println("Saldo insuficiente :(");
            return 0;

        } else if (lev < 0) {
            System.out.println("Nao e possivel fazer levantamento desse valor :(");
            return 0;
        }
        else {
            return lev;
        }
    }
}