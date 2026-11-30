import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        System.out.println("Antes:");
        for (int indice = 0; indice < 10; indice++) {
            System.out.print(numeros[indice] + " ");
        }
        System.out.println();

        System.out.print("Ingrese el número a eliminar: ");
        int eliminar = teclado.nextInt();

        int[] resultado = new int[10];
        int posResultado = 0;

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] != eliminar) {
                resultado[posResultado] = numeros[indice];
                posResultado++;
            }
        }

        System.out.println("Después:");
        for (int indice = 0; indice < posResultado; indice++) {
            System.out.print(resultado[indice] + " ");
        }
        System.out.println();

        teclado.close();
    } // Fin del método main
} // Fin de la clase Ejercicio17