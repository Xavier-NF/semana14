public class Ejercicio19 {
    public static void main(String[] args) {
        int[] arreglo1 = {10, 20, 30, 40, 50};
        int[] arreglo2 = {10, 20, 30, 40, 50};
        boolean iguales = true;

        for (int indice = 0; indice < 5; indice++) {
            if (arreglo1[indice] != arreglo2[indice]) {
                iguales = false;
            }
        }

        if (iguales) {
            System.out.println("Los arreglos son iguales.");
        } else {
            System.out.println("Los arreglos son diferentes.");
        }
    } // Fin del método main
} // Fin de la clase Ejercicio19