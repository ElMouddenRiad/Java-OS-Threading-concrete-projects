package com.esisa.os;

public class Processus extends Thread{
	public Processus(String name) {
		super(name);
	}
	
	@Override
	public void run() {
		do {
			System.out.println(Thread.currentThread().getName()); // afin de recuperer le processus courant et afficher le nom du processus en cours
		}
		while (true);
	}

}
