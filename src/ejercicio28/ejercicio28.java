package ejercicio28;

import java.util.Scanner;

public class ejercicio28 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] números = new int[4];

        System.out.println("Ingrese 4 números:");

        for (int i = 0; i < números.length; i++) {
            números[i] = entrada.nextInt();
        }

        System.out.println("¿Qué número desea buscar?");
        int numBuscado = entrada.nextInt();

        int pos = busquedaLineal(números, numBuscado);

        mostrarResultado(pos, numBuscado);

        System.out.println("Fin del código");
    }

    private static void mostrarResultado(int pos, int numBuscado) {
        if (pos != -1) {
            System.out.println("Número " + numBuscado + " en la posición: " + pos);
        } else {
            System.out.println("Número no encontrado");
        }
    }

    private static int busquedaLineal(int[] números, int numBuscado) {

        for (int i = 0; i < números.length; i++) {
            if (números[i] == numBuscado) {
                return i;
            }
        }

        return -1;
    }
}