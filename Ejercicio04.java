public class Ejercicio04 {
    public static void main(String[] args) {
        int[] numeros = {45, 95, 12, 78, 63, 29};
        int mayor = numeros[0];

        for (int indice = 1; indice < 6; indice++) {
            if (numeros[indice] > mayor) {
                mayor = numeros[indice];
            }
        }

        System.out.println("El número mayor es: " + mayor);
    } // Fin del método main
} // Fin de la clase Ejercicio04