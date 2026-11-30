import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {3, 7, 12, 18, 24, 35, 41, 48, 53, 60, 66, 72, 79, 85, 91};
        int posicion = -1;

        System.out.print("Ingrese un número: ");
        int buscado = teclado.nextInt();

        for (int indice = 0; indice < 15; indice++) {
            if (numeros[indice] == buscado) {
                posicion = indice;
            }
        }

        if (posicion != -1) {
            System.out.println("El número se encuentra en la posición " + posicion);
        } else {
            System.out.println("El número no se encuentra en el arreglo");
        }

        teclado.close();
    } // Fin del método main
} // Fin de la clase Ejercicio12