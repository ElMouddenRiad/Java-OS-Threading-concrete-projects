package com.esisa.os.exercice2;

import java.util.LinkedList;

public class Data {

	    private LinkedList<String> list;

	    public Data() {
	        list = new LinkedList<>();
	    }

	    public void insert(String item) {
	        list.add(item);
	    }

	    public void update(int index, String item) {
	        if (index >= 0 && index < list.size()) {
	            list.set(index, item);
	        }
	    }

	    public void delete(int index) {
	        if (index >= 0 && index < list.size()) {
	            list.remove(index);
	        } 
	    }
	    
	    public int size() {
	        return list.size();
	    }

		public LinkedList<String> getList() {
			return list;
		}

		public void setList(LinkedList<String> list) {
			this.list = list;
		}
	    
	    
	

	
}
