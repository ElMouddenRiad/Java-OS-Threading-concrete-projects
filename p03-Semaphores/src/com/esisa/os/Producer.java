package com.esisa.os;

public class Producer extends Thread{
	private Buffer buffer;
	private Semaphore em; // Semaphore d'Exclusion Mutuelle; 
	private Semaphore empty; // Semaphore entier pour la gestion des cases vides
	private Semaphore full; // Cases pleines
	
	public Producer(String name , Buffer buffer, Semaphore em, Semaphore empty, Semaphore full) {
		super(name);
		this.buffer=buffer;
		this.em=em;
		this.empty=empty;
		this.full=full;
	}
	@Override
	public void run() {
		do {
			empty.waitDijkstra();
			// Verrouiller() : lock()
			em.waitDijkstra();
			buffer.write((int)(Math.random()*9000) + 1000); // Section critique
			// Deverouiller() : unlock()
			em.signalDijkstra();
			full.signalDijkstra();
			
		}
		while (true);
	}
}
