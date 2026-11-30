public class Ejercicio20 {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        int[] pares = new int[20];
        int[] impares = new int[20];
        int contPares = 0;
        int contImpares = 0;

        for (int indice = 0; indice < 20; indice++) {
            if (numeros[indice] % 2 == 0) {
                pares[contPares] = numeros[indice];
                contPares++;
            } else {
                impares[contImpares] = numeros[indice];
                contImpares++;
            }
        }

        System.out.println("Números pares:");
        for (int indice = 0; indice < contPares; indice++) {
            System.out.print(pares[indice] + " ");
        }
        System.out.println();

        System.out.println("Números impares:");
        for (int indice = 0; indice < contImpares; indice++) {
            System.out.print(impares[indice] + " ");
        }
        System.out.println();
    } // Fin del método main
} // Fin de la clase Ejercicio20