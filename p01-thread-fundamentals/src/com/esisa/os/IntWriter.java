package com.esisa.os;

import java.util.List;

public class IntWriter extends Thread {
	private List<Integer> sharedResource; // Resource partagee
	private int count;
	
	public IntWriter(String name, int count, List<Integer> sharedResource) {
		super(name);
		this.sharedResource = sharedResource;
		this.count = count;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < count; i++) {
			sharedResource.add((int)(Math.random()* 9000 + 1000));
		}
	}
	

	
}
