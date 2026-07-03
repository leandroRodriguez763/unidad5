package ejercicio26;

import java.util.ArrayList;
import java.util.Scanner;
import java.lang.System;

public class ejercicio26 {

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
	//Guardamos la cantidad de ELEMENTOS
	 int n = lista.size();
	 	for (int i = 0; i < n-1; i++) {
	 		for (int j = 0; j < n-i-1; j++) {
	 			if (lista.get(j) > lista.get(j+1)) {
	 				int aux = lista.get(j);
	 				lista.set(j,   lista.get(j+1));
	 				lista.set(j+1, aux);
	 			}
	 		}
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
