package com.esisa.os;

import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class FileLogger implements Logger{
	private String source;
	private List<String> messages;
	
	public FileLogger(String source) {
		this.source = source;
		messages = new Vector<String>();		
	}

	@Override
	public void log(String msg) {
		messages.add(msg);
		try {
			PrintWriter out = new PrintWriter(source);
			for (String message : messages) {
				out.println("##" + Thread.currentThread().getName() + " : " + msg + "!");
			}
			out.close();
		}
		catch(Exception e) {
			System.out.println("Erreur : " + e.getMessage());
		}
		
	}

}
