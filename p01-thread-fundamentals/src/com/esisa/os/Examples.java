package com.esisa.os;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Examples {
	public Examples() {
		//exp01();
		//exp02();
		exp03();
	}
	
	void exp01() {
		/*
		 * Processus Leger
		 */
		Processus p1 = new Processus("p1"); // processus qui est une extension de Threads afin de redefinir la methode run
		Processus p2 = new Processus("p2");
		p1.start(); // Appel systeme
		p2.start();
		
		do {
			System.out.println(Thread.currentThread().getName());
		}
		while (true);
		
	}
	
	void exp02() {
		/*
		 * Vector est Thread-safe
		 * Arraylist n'est pas Thread-safe ainsi que Linkedlist
		 * 
		 * Une structure est dite Thread-safe si dans un contexte nulti-threade nous n'allons pas rencontrer de probleme
		 * d'acces concurrent : cad des acces simultanes (en meme temps) a la meme structure.
		 * Une structure est alors dite Thread-safe si les acces a la structure sont synchronises . On peut dire encore
		 * que la structure (Thread-safe) garantie des acces exclusifs => Exclusion Mutelle (Acces synchronises)
		 * Cette structure commune est appelee : Resource Partagee
		 * La fonction ou la methode qui necessite des acces exclusifs s'appelle : Section Critique
		 * Une section critique represente tout code qui devrait s'executer en Exculsion mutuelle pour ne pas avoir
		 * des acces simultanes et causer ainsi des problemes de concurrence d'acces.
		 */
		
		// 1. Creation de la ressource partagee :
		List<Integer> sharedResource = new Vector<>();
		// nous pouvons faire le test avec ArrayList et LinkedList pourfaire la difference
		//List<Integer> sharedResource = new ArrayList<>();
		
		// 2. Creation des objets processus
		IntWriter w1 = new IntWriter ("W1", 1000, sharedResource);
		IntWriter w2 = new IntWriter ("W2", 1000, sharedResource);
		
		// 3. Demarrage des processus
		w1.start();
		w2.start();
		
		// 4. Attendre que les deux processus se terminent
		try {
			// Attendre w1
			w1.join();
			// Attendre w2
			w2.join();
		
		}
		catch (Exception e) {}
		
		// Affichage du resultat
		System.out.println("Resultat :" + sharedResource.size());
	}
	
	void exp03() {
		Buffer buffer = new Buffer(); // Ressource partagee
		Writer w[] = new Writer[2];
		Reader r[] = new Reader[2];
		
		// Creation et demmarrage des writers
		for (int i = 0; i < w.length; i++) {
			w[i] = new Writer("W" + i, buffer);
			w[i].start();
		}
		
		// Creation et demarrage des readers
		for (int i = 0; i < r.length; i++) {
			r[i] = new Reader("R" + i, buffer);
			r[i].start();
		}
		/*
		 * Remarque :
		 * ------------
		 * L'ordre d'execution des processus n'est pas forcement le meme a chaque execution du programme.
		 * Il s'agit en fait d'un travail du systeme d'exploitation qui va le faire en fonction de son contexte
		 * et de l'ordre de reception des requetes. Il s'agit de l'activite d'ordonnancement qui est l'activite
		 * principale du SE. Le module responsable de cette activite est appele : Ordonnanceur (Scheduler)
		 * Il faut ajouter en fait que chaque processus se fera dote d'un laps de temps pendant lequel il pourra
		 * s'executer sans interruption.
		 * Il s'agit de ce qu'on appelle "Quantum de temps" ou simplement "Quantum"
		 * Au bout du quantum, le SE "requisitionne" le processeur au processus courant ou actif (requisition)
		 * Il faut noter qu'un certain nombre d'operations interompent le processus sans que celuis ci ne termine
		 * son quantum 
		 * + Operation d'ES
		 * + sleep()
		 * + wait()
		 * + ...   
		 */
	}
	public static void main(String[] args) {
		new Examples();
	}
}
