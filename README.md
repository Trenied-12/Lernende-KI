# Lernende KI

Ein kleines Autospiel, in dem eine KI selbst lernt, den Hindernissen auf drei Fahrspuren auszuweichen. Das neuronale Netz und das Lernverfahren sind ohne KI-Bibliotheken umgesetzt.

**Java (Swing) · Dezember 2025 bis Januar 2026 · mit KI-Unterstützung entwickelt**

## Wie die KI lernt

- **Neuronales Netz** (`NeuralNetwork.java`): 8 Eingaben, 16 versteckte Neuronen mit ReLU, 3 Ausgaben. Vorwärtsrechnung und Training mit Backpropagation sind von Hand implementiert.
- **Eingaben:** Abstand zum nächsten Auto auf jeder Spur, ob eine Spur gerade frei ist, eigene Spur und Geschwindigkeit
- **Ausgaben:** links, geradeaus, rechts
- **Q-Learning** (`AIController.java`): Für jede Aktion schätzt das Netz, wie gut sie langfristig ist. Belohnung gibt es für Abstand zu den Autos, eine hohe Strafe für einen Unfall und eine kleine Strafe für unnötige Spurwechsel.
- **Erkunden und Ausnutzen:** Am Anfang probiert die KI oft zufällige Aktionen aus (Epsilon-Greedy). Mit der Zeit verlässt sie sich immer mehr auf das Gelernte.
- **Zum Vergleich** gibt es einen festen, regelbasierten Algorithmus (`AlgorithmController.java`).

## Was nicht geklappt hat

Am schwierigsten war die Bewertung: Was zählt als gut, was als schlecht? Die KI hat immer wieder Schlupflöcher gefunden, mit denen sie im Durchschnitt gut abschnitt. Mein Ziel war aber ein verlässlich hoher Punktestand, auch wenn das mehr Risiko bedeutet. Die Werte so einzustellen, dass die KI in diese Richtung lernt, ist mir nicht so gelungen, wie ich es wollte.

## Starten

`artifical_intelligence.Main` in Eclipse starten. Die Grafiken lädt das Spiel aus dem Ordner `res` im Projektordner (`Bike.png`, `Car1.png` bis `Car6.png`, `Tree1.png` bis `Tree6.png`). Sie sind nicht im Repository enthalten. Ohne sie zeichnet das Spiel einfache Ersatzformen, die KI lernt genauso.
