public class Ejercicio03 {
    public static void main(String[] args) {
        double[] notas = {16.0, 20.0, 16.0, 16.0, 18.0};
        double suma = 0;

        for (int indice = 0; indice < 5; indice++) {
            suma = suma + notas[indice];
        }

        double promedio = suma / 5;
        System.out.println("Suma de notas: " + suma);
        System.out.println("Promedio: " + promedio);
    } // Fin del método main
} // Fin de la clase Ejercicio03