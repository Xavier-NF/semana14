public class Ejercicio16 {
    public static void main(String[] args) {
        int[] numeros = {45, 90, 12, 85, 63, 74};
        int mayor;
        int segundoMayor;

        if (numeros[0] >= numeros[1]) {
            mayor = numeros[0];
            segundoMayor = numeros[1];
        } else {
            mayor = numeros[1];
            segundoMayor = numeros[0];
        }

        for (int indice = 2; indice < 6; indice++) {
            if (numeros[indice] > mayor) {
                segundoMayor = mayor;
                mayor = numeros[indice];
            } else if (numeros[indice] > segundoMayor && numeros[indice] != mayor) {
                segundoMayor = numeros[indice];
            }
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Segundo mayor: " + segundoMayor);
    } // Fin del método main
} // Fin de la clase Ejercicio16