public class Ejercicio10 {
    public static void main(String[] args) {
        int[] numeros = {12, -5, 8, -3, 19, 11, 4, 25, 7, 1};
        int positivos = 0;
        int negativos = 0;

        for (int indice = 0; indice < 10; indice++) {
            if (numeros[indice] > 0) {
                positivos++;
            } else if (numeros[indice] < 0) {
                negativos++;
            }
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
    } // Fin del método main
} // Fin de la clase Ejercicio10