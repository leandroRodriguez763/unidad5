package ejercicio27;

import java.util.ArrayList;
import java.util.Scanner;
import java.lang.System;

public class ejercicio27 {

	public static void main(String[] args) {
		
	ArrayList<Integer> lista = new ArrayList<>();
			ingresarNumeros(lista);
			medirTiempo();
			ordenarNumero(lista);
			medirTiempo();
			mostrarLista(lista);
		
	}

	private static void medirTiempo() {
		  long inicio = System.nanoTime();

	        // Código que quieres medir
	        for (int i = 0; i < 1000000; i++) {
	            Math.sqrt(i);
	        }

	        long fin = System.nanoTime();

	        long duracion = fin - inicio;

	        System.out.println("Tiempo: " + duracion + " ns");
	        
	}


	private static void mostrarLista(ArrayList<Integer> lista) {
		System.out.println("Lista de numeros: ");
		System.out.println(lista);
	}

	private static void ordenarNumero( ArrayList<Integer> lista) {
		for (int i = 1; i < lista.size(); i++) {
			int actual = lista.get(i);
			int j = i - 1;
		while (j >= 0 && lista.get(j) > actual) {
				lista.set(j+1, lista.get(j));
				j--;
			}
			lista.set(j+1, actual);
		}
	
	}

	private static ArrayList<Integer> ingresarNumeros(ArrayList<Integer> lista) {
		Scanner entrada = new Scanner(System.in);
		int ingNumeros = 0;
		
		System.out.println("Ingrese 4 numeros: ");
		
		for (int i = 0; i < 4; i++) {
			ingNumeros = entrada.nextInt();
			lista.add(ingNumeros);
		}
		
		return lista;
	}
	
}
