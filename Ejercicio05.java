public class Ejercicio05 {
    public static void main(String[] args) {
        int[] numeros = {45, 95, 7, 78, 63, 29};
        int menor = numeros[0];

        for (int indice = 1; indice < 6; indice++) {
            if (numeros[indice] < menor) {
                menor = numeros[indice];
            }
        }

        System.out.println("El número menor es: " + menor);
    } // Fin del método main
} // Fin de la clase Ejercicio05