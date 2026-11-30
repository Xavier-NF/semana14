import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {4, 9, 15, 23, 28, 34, 42, 51, 67, 80};
        boolean encontrado = false;

        System.out.print("Ingrese un número a buscar: ");
        int buscado = teclado.nextInt();

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] == buscado) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println("Número encontrado");
        } else {
            System.out.println("Número no encontrado");
        }

        teclado.close();
    } // Fin del método main
} // Fin de la clase Ejercicio08