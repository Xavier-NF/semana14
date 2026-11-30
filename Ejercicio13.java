import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {8, 3, 8, 5, 8, 12, 8, 7, 3, 10};
        int contador = 0;

        System.out.print("Ingrese un número para contar sus repeticiones: ");
        int buscado = teclado.nextInt();

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] == buscado) {
                contador++;
            }
        }

        System.out.println("El número " + buscado + " aparece " + contador + " veces.");
        teclado.close();
    } // Fin del método main
} // Fin de la clase Ejercicio13