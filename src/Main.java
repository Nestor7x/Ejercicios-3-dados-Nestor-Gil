import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        int d1, d2, d3, suma1=0, suma2=0, suma3=0;
        for ( int i=1; i<=20; i++) {

            d1=aleatorio.nextInt(7-1)+1;
            System.out.println("Dado 1 generado: "+d1);
            suma1+=d1;

            d2=aleatorio.nextInt(7-1)+1;
            System.out.println("Dado 2 generado: "+d2);
            suma2+=d2;

            d3=aleatorio.nextInt(7-1)+1;
            System.out.println("Dado 3 generado: "+d3);
            suma3+=d3;

        }

        System.out.println("Suma 1 generada: "+suma1);
        System.out.println("Suma 2 generada: "+suma2);
        System.out.println("Suma 3 generada: "+suma3);

        if (suma1>suma2 && suma1>suma3) {
            System.out.println("El dado ganador es: Dado 1");
            if (suma2>suma3) {
                System.out.println("Segundo lugar: Dado 2");
                System.out.println("Tercer lugar: Dado 3");
            } else {
                System.out.println("Segundo lugar: Dado 3");
                System.out.println("Tercer lugar: Dado 2");
            }

        }
        if (suma2>suma1 && suma2>suma3) {
            System.out.println("El dado ganador es: Dado 2");
            if (suma1>suma3) {
                System.out.println("Segundo lugar: Dado 1");
                System.out.println("Tercer lugar: Dado 3");
            } else {
                System.out.println("Segundo lugar: Dado 3");
                System.out.println("Tercer lugar: Dado 1");
            }

        }
        if (suma3>suma1 && suma3>suma2) {
            System.out.println("El dado ganador es: Dado 3");
            if (suma1>suma2) {
                System.out.println("Segundo lugar: Dado 1");
                System.out.println("Tercer lugar: Dado 2");
            } else {
                System.out.println("Segundo lugar: Dado 2");
                System.out.println("Tercer lugar: Dado 1");
            }

        }
    }
}