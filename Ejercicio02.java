public class Ejercicio02 {
    public static void main(String[] args) {
        int[] numeros = {20, 22, 27, 34, 67};
        int suma = 0;

        for (int indice = 0; indice < 5; indice++) {
            suma = suma + numeros[indice];
        }

        System.out.println("La suma total es: " + suma);
    } // Fin del método main
} // Fin de la clase Ejercicio02