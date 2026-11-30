public class Ejercicio07 {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 11, 13, 17, 20, 23, 26, 29};
        int impares = 0;

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] % 2 != 0) {
                impares++;
            }
        }

        System.out.println("Cantidad de números impares: " + impares);
    } // Fin del método main
} // Fin de la clase Ejercicio07