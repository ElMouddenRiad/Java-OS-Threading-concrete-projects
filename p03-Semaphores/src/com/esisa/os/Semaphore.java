package com.esisa.os;

/*
 * La notion des semaphores a ete cree par Dijkstra en 1965
 */

public class Semaphore {
	private int value;
	private String name;
	
	public Semaphore(String name) {
		this.name=name;
		init(1); // Semaphore d'Exclusion Mutuelle
	}
	
	public Semaphore(String name, int value) {
		this.name=name;
		init(value);
	}
	
	// primitives de Dijkstra (3) : init(), wait(), signal()
	synchronized public void init(int value) {
		this.value=value;
	}
	
	// Verouiller
	synchronized public void waitDijkstra() {
		value--;
		if(value<0) {
			bloquer();
		}
	}
	
	// Deverouiller
	synchronized public void signalDijkstra() {
		value++;
		if ( value <= 0) {
			reveiller();
		}
	}
	
	private void bloquer() {
		try{
			wait();
		}
		catch (Exception e) {}
	}
	
	private void reveiller() {
		notify();
	}

}
