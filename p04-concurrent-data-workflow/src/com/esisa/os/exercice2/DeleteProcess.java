package com.esisa.os.exercice2;

public class DeleteProcess extends Thread {
	private Input input;
	private Data data;
	private Semaphore em; // Semaphore d'exclusion mutuelle
	

	
    public DeleteProcess(Input input, Data data, Semaphore em) {
		super();
		this.input = input;
		this.data = data;
		this.em=em;
	}
    
	public DeleteProcess() {
		super();
	}





	@Override
    public void run() {
        while (true) {
        		
        	if (input != null) {
        		em.waitDijkstra();
        		int size = data.size();
        		em.signalDijkstra();

        		if (size > 0) {
                	int index = input.selectIndex(size);
                	em.waitDijkstra(); // Verrouiller
                	data.delete(index);
				System.out.println(getName() + " -> delete index: " + index + " (size=" + data.size() + ")");
                	em.signalDijkstra();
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
