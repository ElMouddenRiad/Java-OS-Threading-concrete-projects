package com.esisa.os.animation;

public class Task implements Runnable {
	// implementation de Thread a l'interieur de task au lieu de Thread p1 = new Thread(new Task(),"P01");
	private Thread runner;
	
	
	public Task(String name) {
		runner = new Thread(this, name);
	}
	
	// Delegate Method
	public void start() {
		runner.start();
	}
	
	@Override
	public void run() {
		do {
			System.out.println(Thread.currentThread().getName());
		}
		while (true);
	}

}
