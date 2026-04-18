package com.esisa.os;

import java.util.Arrays;

import javax.swing.JFrame;

/*
 * Probleme du Producteur/Consommateur
 */

public class ProducerConsumer extends JFrame {
	private static final long serialVersionUID = 1L;
	private Buffer buffer;
	private Producer producers[];
	private Consumer consumers[];
	private Semaphore em,empty,full;
	
	private ConsoleObserver consoleObserver;
	private PanelObserver panelObserver;

	public ProducerConsumer() {
		init();
		userInterface();
		createProducers(3);
		createConsumers(1);
		//observe();
	}
	
	private void init() {
		int size =10;
		buffer = new Buffer(size);
		//buffer.setLogger(new ConsoleLogger());
		//buffer.setLogger(new FileLogger("resources/logs/buffer.log"));
		consoleObserver = new ConsoleObserver(buffer);
		panelObserver = new PanelObserver(buffer,60);
		
		em = new Semaphore("Exclusion Mutuelle");
		
		empty = new Semaphore("Cases Vides", size);
		
		full = new Semaphore("Cases Pleines", 0);
	}
	
	private void createProducers(int n) {
		producers = new Producer[n];
		for (int i = 0; i< producers.length; i++) {
			producers[i] = new Producer("P" + i, buffer,em,empty,full);
			producers[i].start();
		}
	}
	
	private void createConsumers(int n) {
		consumers = new Consumer[n];
		for (int i = 0; i< consumers.length; i++) {
			consumers[i] = new Consumer("C" + i, buffer,em,empty, full);
			consumers[i].start();
		}
	}
	
	// Lire le contenu du tempon
	void observe() {
		do {
			System.out.println(Arrays.toString(buffer.getData()));
			Buffer.pause();
		}
		while(true);
	}
	
	public void userInterface() {
		setContentPane(panelObserver);
		pack();//pour donner la taille convenable
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		setVisible(true);
	}
	
	public static void main(String[] args) {
		new ProducerConsumer();
	}

}
