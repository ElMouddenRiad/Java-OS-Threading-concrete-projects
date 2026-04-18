# p02-Animation - Visualisation de threads

## Ce que montre ce projet

- Mise en scene graphique (Swing) d'executions concurrentes.
- Separation entre logique des taches et couche UI.

## Lancer

```bash
javac -d out src/com/esisa/os/animation/*.java src/com/esisa/os/animation/app/*.java
java -cp out com.esisa.os.animation.Examples
```

Points d'entree:

- `src/com/esisa/os/animation/Examples.java`
- `src/com/esisa/os/animation/app/Animation.java`
