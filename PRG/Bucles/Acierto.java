import java.util.Scanner;

public class Acierto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Acierta un numero del 1 al 10");

        int numero = (int) (Math.random()*10 + 1);

        boolean acierto = false;

        do {
            System.out.print("Dime un numero: ");
            int n = sc.nextInt();
            if (n == numero){
                acierto = true;
                System.out.println("Has acertado!!!! :) ");
            }


        }while(!acierto);
    }
}
