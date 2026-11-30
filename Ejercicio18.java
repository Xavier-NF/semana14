public class Ejercicio18 {
    public static void main(String[] args) {
        int[] arreglo1 = {5, 10, 15, 20, 25};
        int[] arreglo2 = {30, 35, 40, 45, 50};
        int[] union = new int[10];

        for (int indice = 0; indice < 5; indice++) {
            union[indice] = arreglo1[indice];
        }

        for (int indice = 0; indice < 5; indice++) {
            union[indice + 5] = arreglo2[indice];
        }

        for (int indice = 0; indice < 10; indice++) {
            System.out.print(union[indice] + " ");
        }
        System.out.println();
    } // Fin del método main
} // Fin de la clase Ejercicio18