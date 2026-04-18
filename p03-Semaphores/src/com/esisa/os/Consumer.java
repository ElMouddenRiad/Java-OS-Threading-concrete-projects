package com.esisa.os;

public class Consumer extends Thread{
	private Buffer buffer;
	private Semaphore em; // Semaphore d'exclusion mutuelle
	private Semaphore full; // Cases pleines
	private Semaphore empty; // Semaphore entier pour la gestion des cases vides

	public Consumer(String name, Buffer buffer, Semaphore em, Semaphore empty, Semaphore full) {
		super(name);
		this.buffer=buffer;
		this.em=em;
		this.full=full;
		this.empty=empty;
	}
	
	@Override
	public void run() {
		do {
			full.waitDijkstra();
			em.waitDijkstra(); // Verrouiller
			buffer.read(); // Section critique
			em.signalDijkstra(); // Deverouiller
			empty.signalDijkstra();
		}
		while(true);
	}

}
