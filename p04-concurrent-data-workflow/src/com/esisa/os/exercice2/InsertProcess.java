package com.esisa.os.exercice2;

public class InsertProcess extends Thread {
	private Input input;
	private Data data;
	private Semaphore em; // Semaphore d'exclusion mutuelle
	
	
	public InsertProcess(Input input, Data data, Semaphore em) {
		super();
		this.input = input;
		this.data = data;
		this.em=em;
	}
	public InsertProcess() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void run() {
		while(true){
			if (input != null) {
                
			//full.waitDijkstra();	
			String in = input.selectItem();
			em.waitDijkstra();
			data.insert(in);
			System.out.println(getName() + " -> insert: " + in + " (size=" + data.size() + ")");
			em.signalDijkstra();
			//empty.signalDijkstra();
            }
			pause(100);
		}
	}

	private void pause(long millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	

	
}
