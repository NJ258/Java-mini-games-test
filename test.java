import java.util.Scanner;

public class test {
    public static void main(String []args){
        
        Scanner sc = new Scanner(System.in);

        int x = 1;
        int calc = 1;

        System.out.print("Digite um numero: ");
        int num = sc.nextInt();

        while (x <= num) {
            calc *= x;
            x++;
        }
        System.out.printf("X! = %d", calc);


        sc.close();
    }
}
