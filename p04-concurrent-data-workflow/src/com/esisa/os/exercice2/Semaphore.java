package com.esisa.os.exercice2;

public class Semaphore {
	private int value;
	private String name;
	
	public Semaphore(String name) {
		this.name=name;
		init(1); 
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

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	

}
