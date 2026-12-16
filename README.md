# Lernende KI

Ein kleines Autospiel, in dem eine KI selbst lernt, den Hindernissen auf drei Fahrspuren auszuweichen. Das neuronale Netz und das Lernverfahren habe ich komplett selbst programmiert, ohne KI-Bibliotheken.

**Selbst entwickelt · Java (Swing) · Dezember 2025 bis Januar 2026**

## Wie die KI lernt

- **Neuronales Netz** (`NeuralNetwork.java`): 8 Eingaben, 16 versteckte Neuronen mit ReLU, 3 Ausgaben. Vorwärtsrechnung und Training mit Backpropagation sind von Hand implementiert.
- **Eingaben:** Abstand zum nächsten Auto auf jeder Spur, ob eine Spur gerade frei ist, eigene Spur und Geschwindigkeit
- **Ausgaben:** links, geradeaus, rechts
- **Q-Learning** (`AIController.java`): Für jede Aktion schätzt das Netz, wie gut sie langfristig ist. Belohnung gibt es für Abstand zu den Autos, eine hohe Strafe für einen Unfall und eine kleine Strafe für unnötige Spurwechsel.
- **Erkunden und Ausnutzen:** Am Anfang probiert die KI oft zufällige Aktionen aus (Epsilon-Greedy). Mit der Zeit verlässt sie sich immer mehr auf das Gelernte.
- **Zum Vergleich** gibt es einen festen, regelbasierten Algorithmus (`AlgorithmController.java`).

## Starten

`artifical_intelligence.Main` in Eclipse starten. Die Fahrzeug- und Baumgrafiken sind nicht im Repository enthalten. Der Ordner wird in `Game.java` festgelegt.
