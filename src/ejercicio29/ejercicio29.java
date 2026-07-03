package ejercicio29;

import java.util.Scanner;
import java.lang.System;

public class ejercicio29 {
	static Scanner entrada = new Scanner(System.in);
	
    public static void main(String[] args) {
        
        int[] numeros = new int[4];
        
        ingresarNumeros(numeros);
        
        System.out.println("Que número desea buscar?");
        int numBuscado = entrada.nextInt();

        int pos = ordenarNumero(numeros, numBuscado);

        mostrarLista(pos, numBuscado);
    }

    private static void mostrarLista(int pos, int numBuscado) {
    	if (pos != -1) {
	        System.out.println("Número " + numBuscado + " en la posición: " + pos);
		}    else {
	        System.out.println("Número no encontrado");
		}
    }

    private static int ordenarNumero(int[] numeros, int numBuscado) {
    	  int inicio = 0;
    	    int fin    = numeros.length - 1;
    	    while (inicio <= fin) {
    	        int medio = (inicio + fin) / 2;
    	        if (numeros[medio] == numBuscado)
    	            return medio;
    	        else if (numeros[medio] < numBuscado)
    	            inicio = medio + 1;
    	        else
    	            fin = medio - 1;
    	    }
    	    return -1;
    }

    private static int[] ingresarNumeros(int[] numeros) {

        System.out.println("Ingrese 4 numeros:");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = entrada.nextInt();
        }
        
        return numeros;
    }
}