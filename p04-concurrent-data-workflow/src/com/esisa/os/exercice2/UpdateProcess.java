package com.esisa.os.exercice2;

public class UpdateProcess extends Thread{
	private Input input;
	private Data data;
	private Semaphore em; // Semaphore d'exclusion mutuelle
	public UpdateProcess(Input input, Data data, Semaphore em) {
		super();
		this.input = input;
		this.data = data;
		this.em=em;
	}

	public UpdateProcess() {
		super();
	}

	@Override
	public void run() {
		while(true){
			if (input != null) {
				em.waitDijkstra();
				int size = data.size();
				em.signalDijkstra();

				if (size > 0) {
	            int index = input.selectIndex(size);
	            String in = input.selectItem();
					//full.waitDijkstra();	
					em.waitDijkstra();
	                data.update(index, in);
					System.out.println(getName() + " -> update index: " + index + " with " + in + " (size=" + data.size() + ")");
	    			em.signalDijkstra();
	    			//empty.signalDijkstra();
				}
				}
            pause(120);
                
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
