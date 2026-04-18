package com.esisa.os.exercice2;


public class Main {
    private Data data;  
    private Input input;
    private Semaphore em;
    
	public Main() {
		init();
		createUpdate(3);
		createInsert(1);
		createDelete(2);
	}
    
	private void init() {
		data = new Data();
		input = new Input();
		
		em = new Semaphore("Exclusion Mutuelle");
		
	}
	
	private void createInsert(int n) {
		InsertProcess[] insert = new InsertProcess[n];
		for (int i = 0; i< insert.length; i++) {
			insert[i] = new InsertProcess(input,data,em);
			insert[i].setName("Insert-" + i);
			insert[i].start();
		}
	}
	
	private void createUpdate(int n) {
		UpdateProcess[] update = new UpdateProcess[n];
		for (int i = 0; i< update.length; i++) {
			update[i] = new UpdateProcess(input,data,em);
			update[i].setName("Update-" + i);
			update[i].start();
		}
	}
	
	private void createDelete(int n) {
		DeleteProcess[] delete = new DeleteProcess[n];
		for (int i = 0; i< delete.length; i++) {
			delete[i] = new DeleteProcess(input,data,em);
			delete[i].setName("Delete-" + i);
			delete[i].start();
		}
	}
    
    
    public static void main(String[] args) {
    	new Main();
        /*Data data = new Data();
        Input input = new Input();
        
        em = new Semaphore("Exclusion Mutuelle");
        
        InsertProcess insertProcess = new InsertProcess(input, data,em);
        UpdateProcess updateProcess = new UpdateProcess(input, data,em);
        DeleteProcess deleteProcess = new DeleteProcess(input, data,em);
        
        insertProcess.run();
        updateProcess.run();
        deleteProcess.run();*/
    }

}
