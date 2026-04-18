# p04-concurrent-data-workflow - Concurrent Data Synchronization

## Scope

Projet de synchronisation concurrente revise pour publication:

- initialisation correcte des composants partages;
- synchronisation des threads avec semaphore d'exclusion mutuelle;
- corrections sur la generation d'entrees et les index;
- traces console lisibles pour observer le comportement concurrent.

Le projet contient deux exercices:

1. `exercice1`: animation Swing.
2. `exercice2`: simulation concurrente `insert/update/delete` sur une structure partagee.

## Run

```bash
javac -d out src/com/esisa/os/exercice1/*.java src/com/esisa/os/exercice2/*.java
java -cp out com.esisa.os.exercice2.Main
```

Option UI:

```bash
java -cp out com.esisa.os.exercice1.Animation
```

## Skills Demonstrated

- Java threads (`Thread`, `start`, coordination between workers)
- critical section protection with custom semaphore
- shared state management under concurrent access
- project hardening from academic prototype to publishable demo
