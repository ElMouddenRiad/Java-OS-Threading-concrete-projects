package com.esisa.os;

public class ConsoleLogger implements Logger{

	public ConsoleLogger() {
		
	}

	@Override
	public void log(String msg) {
		System.out.println("##" + Thread.currentThread().getName() + " : " + msg + "!");
		
	}

}
