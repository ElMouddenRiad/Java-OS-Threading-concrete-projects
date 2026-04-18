# Java OS Threading - Academic Projects (2024)

Repository de projets academiques en Java autour des threads, de la synchronisation et des semaphores.

## FR - Presentation

Ce depot regroupe une selection de projets du module OS (2024), nettoyes et structures pour une publication professionnelle sur GitHub.

### Projets

1. `p01-thread-fundamentals`
   Fondamentaux des threads Java, partage de ressources et exclusion mutuelle.
2. `p02-Animation`
   Animation Swing pour visualiser des comportements concurrents.
3. `p03-Semaphores`
   Producteur/consommateur avec semaphores, observation console/UI et journalisation.
4. `p04-concurrent-data-workflow`
   Workflow concurrent `insert/update/delete` sur donnees partagees avec synchronisation.

### Execution rapide

Prerequis: JDK 8+ avec `javac` et `java` dans le `PATH`.

```bash
# p01-thread-fundamentals
cd p01-thread-fundamentals
javac -d out src/com/esisa/os/*.java
java -cp out com.esisa.os.Examples

# p02-Animation
cd ../p02-Animation
javac -d out src/com/esisa/os/animation/*.java src/com/esisa/os/animation/app/*.java
java -cp out com.esisa.os.animation.Examples

# p03-Semaphores
cd ../p03-Semaphores
javac -d out src/com/esisa/os/*.java
java -cp out com.esisa.os.ProducerConsumer

# p04-concurrent-data-workflow
cd ../p04-concurrent-data-workflow
javac -d out src/com/esisa/os/exercice1/*.java src/com/esisa/os/exercice2/*.java
java -cp out com.esisa.os.exercice2.Main
```

## EN - Overview

This repository contains a curated set of 2024 academic Java OS projects focused on multithreading, synchronization, and semaphore-based concurrency.

### Included Projects

1. `p01-thread-fundamentals`: Java thread basics, shared resources, and mutual exclusion.
2. `p02-Animation`: Swing-based visualization of concurrent behavior.
3. `p03-Semaphores`: Producer-consumer implementation with semaphores and observers.
4. `p04-concurrent-data-workflow`: Concurrent insert/update/delete workflow on shared data.

