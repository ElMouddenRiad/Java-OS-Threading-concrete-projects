package com.esisa.os.animation;

public class Examples {
	public Examples(){
		exp01();
	}
	
	void exp01() {
		Task p1 = new Task("P01");
		p1.start();
		Task p2 = new Task("P02");
		p2.start();
	}
	public static void main(String[] args) {
		new Examples();

	}

}
