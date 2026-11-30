public class Ejercicio11 {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] copia = new int[10];

        for (int indice = 0; indice < 10; indice++) {
            copia[indice] = original[indice];
        }

        System.out.println("Arreglo original:");
        for (int indice = 0; indice < 10; indice++) {
            System.out.print(original[indice] + " ");
        }
        System.out.println();

        System.out.println("Arreglo copiado:");
        for (int indice = 0; indice < 10; indice++) {
            System.out.print(copia[indice] + " ");
        }
        System.out.println();
    } // Fin del método main
} // Fin de la clase Ejercicio11