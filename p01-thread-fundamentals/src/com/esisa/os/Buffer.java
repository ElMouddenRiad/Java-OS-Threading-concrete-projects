package com.esisa.os;

import static com.esisa.os.Util.*;

/*
 * Tempon partage => Resource partagee
 */
public class Buffer {
	
	public Buffer(){
		
	}
	
	/*
	 * Synchronisation des processus :
	 * --------------------------------
	 * La methode "write()" est une Section Critique
	 * => Necessite de l'exclusion mutuelle
	 * => Nous utilisons ici pour assurer l'exclusion mutuelle du mecanisme des moniteurs ( ou simplement
	 * les moniteurs) concretises en Java a l'aide du modificateur synchronized
	 * Un objet d'une classe dont les methodes sont "Sychronized" est un "moniteur"
	 * et on ne peut avoir a l'interieur d'un moniteur qu'un et un seul processus
	 * Un moniteur est par consequent une structure a acces exclusif
	 * => Des qu'un processus est a l'interieur d'un moniteur, tout autre processus desirant executer une methode "Synchronized
	 * du meme moniteur sera bloque a l'exterieur de celui ci et ne pourra y acceder qu'apres que le premier processus
	 * libere le moniteur.
	 * On peut alors deduire que c'est la difference entre les methodes de la classe Vector et celles de la classe ArrayList :
	 * 
	 * Pour Vector  :
	 * ---------------
	 * + synchronized public void add(Objet element) {...}
	 * 
	 * Pour ArrayList :
	 * ---------------
	 * + public void add(Objet element) {...}
	 */
	
	// Section Critique => necessite l'exclusion mutuelle avec le modificateur synchronized
	synchronized void write() {
		print("Debut ecriture");
		pause(100);
		print("Fin ecriture");
	}
	
	synchronized void read() {
		print("Debut lecture");
		pause(100);
		print("Fin lecture");
	}
	
	
}
