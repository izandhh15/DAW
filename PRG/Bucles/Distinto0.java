import java.util.Scanner;

public class Distinto0 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int num;

    do {
        System.out.print("Introduzca un numero: ");
        num = read.nextInt();

        System.out.println("Has introducido un: "+num);
    } while (num >= 0);
        System.out.println("FIN DEL PROGRAMA");

        read.close();

    }
}
