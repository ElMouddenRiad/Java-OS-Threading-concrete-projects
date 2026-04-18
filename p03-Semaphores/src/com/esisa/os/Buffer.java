package com.esisa.os;

import java.util.List;
import java.util.Vector;

public class Buffer {
	private Object data[];
	private int writeHead = 0, readHead = 0;
	
	// 1ere modificaion apres Logger
	private Logger logger;
	private List<Observer> observers;
	
	private int currentWritePosition=0;
	private Thread currentProducer = null;
	
	private int currentReadPosition=0;
	private Thread currentConsumer = null;
	private Object item;
	
	public Buffer(int size) {
		data = new Object[size];
		observers = new Vector<Observer>();
	}
	
	public void add (Observer observer) {
		observers.add(observer);
	}
	
	private void notifyObservers() {
		for (Observer observer : observers) {
			observer.update();
		}
	}
	
	void write(Object item) {
		log("Start Write()");
		currentWritePosition = writeHead;
		currentProducer = Thread.currentThread();
		data[writeHead] = item;
		writeHead = (writeHead < data.length - 1) ? writeHead + 1 : 0;
		notifyObservers();
		pause();
		currentProducer=null;
		log("End Write()");
	}
	
	public Object read() {
		log("Start Read()");
		currentReadPosition = readHead;
		currentConsumer = Thread.currentThread();
		item = data[readHead];
		// consommation de l'info donc nulle
		data[readHead] = null;
		readHead = (readHead < data.length-1) ? readHead+1 : 0;
		notifyObservers();
		pause();
		currentConsumer=null;
		log("End Read()");
		return item;
	}
	
	public static void pause() {
		try {
			Thread.sleep(1000);
		}
		catch (Exception e) {}
	}
	
	// 2 eme modification apres Logger
	public void setLogger(Logger logger) {
		this.logger=logger;
	}
	
	// 3 eme modification
	private void log(String msg) {
		if (logger!= null) {
			logger.log(msg);
		}
	}
	
	public Object[] getData() {
		return data;
	}
	
	public int getWriteHead() {
		return writeHead;

	}
	
	public int getReadHead() {
		return readHead;
	}
	
	public Thread getCurrentProducer() {
		return currentProducer;
	}
	
	public int getCurrentWritePosition() {
		return currentWritePosition;
	}
	
	public Thread getCurrentConsumer() {
		return currentConsumer;
	}
	
	public int getCurrentReadPosition() {
		return currentReadPosition;
	}
	
	public Object getItem() {
		return item;
	}

}
