package com.esisa.os;

public class Writer extends Thread {
	private Buffer buffer;
	
	public Writer(String name, Buffer buffer) {
		super(name);
		this.buffer=buffer;
		
	}
	
	@Override
	public void run() {
		do {
			buffer.write();
		}
		while(true);
	}

}
