public class Ejercicio06 {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 11, 14, 18, 20, 23, 26, 29};
        int pares = 0;

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] % 2 == 0) {
                pares++;
            }
        }

        System.out.println("Cantidad de números pares: " + pares);
    } // Fin del método main
} // Fin de la clase Ejercicio06