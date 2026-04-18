package com.esisa.os.exercice2;

import java.util.Random;

public class Input {
    private int max;
	private Random random;
    
	public Input() {
		super();
		random = new Random();
	}

	public Input(int max) {
		super();
		this.max = max;
		random = new Random();
	}

	public synchronized int selectIndex(int max) {
		if (max <= 0) {
			return 0;
		}
		int n = (int)(Math.random()*max);
			return n;
        
    } 
	
    synchronized public String selectItem() {
    	char randomChar = (char) ('A' + random.nextInt(20));
        return Character.toString(randomChar);
    }

	public int getMax() {
		return max;
	}

	public void setMax(int max) {
		this.max = max;
	}

	public Random getRandom() {
		return random;
	}

	public void setRandom(Random random) {
		this.random = random;
	}
    
    



}
