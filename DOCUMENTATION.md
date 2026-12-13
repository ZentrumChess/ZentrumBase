# JonasEngine – Code-Dokumentation

Diese Dokumentation beschreibt die Kotlin-Dateien im Verzeichnis `src/` auf Basis des aktuellen Stands von `master`.

## Überblick

Das Projekt ist ein einfacher Schach-Prototyp mit drei Kotlin-Dateien:

| Datei | Aufgabe |
|---|---|
| `Main.kt` | Einstiegspunkt des Programms und Aufruf der Initialisierung sowie der GUI |
| `board.kt` | Repräsentation und Initialisierung des Schachbretts |
| `WindowGUI.kt` | Swing-Oberfläche mit Startauswahl und grafischer Brettdarstellung |

## `Main.kt`

Enthält die Einstiegspunkt-Funktion `main()`.

Ablauf:
1. `initializeBoard()` befüllt das globale Brett-Array mit der Startaufstellung.
2. `board()` gibt das Brett in der Konsole aus.
3. `chessgui()` startet das grafische Swing-Fenster.

Die Datei enthält selbst keine Schachlogik; sie verbindet die Funktionen der anderen Dateien.

## `board.kt`

Diese Datei enthält die Datenstruktur und grundlegende Funktionen für das Schachbrett.

### Figuren-Codierung

Die Figuren werden als Ganzzahlen gespeichert:
- Positive Zahlen stehen für weiße Figuren.
- Negative Zahlen stehen für schwarze Figuren.
- `1` / `-1`: Bauer
- `2` / `-2`: Springer
- `3` / `-3`: Läufer
- `4` / `-4`: Turm
- `5` / `-5`: Dame
- `6` / `-6`: König
- `0`: leeres Feld (Standardwert eines Kotlin-`IntArray`)

### Arrays und Variablen

- `blackbackrank`: Figuren der schwarzen Grundreihe.
- `blackpawns`: acht schwarze Bauern.
- `whitebackrank`: Figuren der weißen Grundreihe.
- `whitepawns`: acht weiße Bauern.
- `board`: zweidimensionales Array mit 8 Reihen und 8 Spalten.
- `color`: steuert aktuell, ob die Initialisierung bzw. Konsolenausgabe ausgeführt wird. Der aktuelle Standardwert ist `1`.
- `posnum`, `poslet` und `testauslesung`: derzeit deklarierte Variablen, die in dieser Datei noch nicht verwendet werden.

### `initializeBoard()`

Wenn `color == 1` gilt, kopiert die Funktion die vorbereiteten Figuren-Arrays in das globale Brett:
- Zeile `7`: weiße Grundreihe
- Zeile `6`: weiße Bauern
- Zeile `1`: schwarze Bauern
- Zeile `0`: schwarze Grundreihe

Die übrigen Felder bleiben zunächst bei `0`. Die Funktion setzt nicht explizit alle Felder zurück, bevor sie die Startaufstellung einträgt.

### `board()`

Wenn `color == 1` gilt, gibt die Funktion jede der acht Reihen mit `contentToString()` in der Konsole aus. Anschließend wird eine Leerzeile ausgegeben.

## `WindowGUI.kt`

Diese Datei erstellt die grafische Oberfläche mit Java Swing.

### `fieldcolor`

Globale Variable vom Typ `java.awt.Color`. Sie legt die Farbe der aktuell gezeichneten Felder fest. Der Startwert ist RGB `(255, 65, 65)`.

### Klasse `ChessBoard`

`ChessBoard` erbt von `JPanel` und überschreibt `paintComponent(g: Graphics)`.

Die Methode:
1. ruft zuerst `super.paintComponent(g)` auf,
2. durchläuft mit zwei Schleifen die Koordinaten von 0 bis 7,
3. prüft mit `(col + row) % 2 == 0`, welche Felder eingefärbt werden,
4. zeichnet diese Felder mit `fillRect()` in `fieldcolor`.

Damit wird aktuell nur eine Feldfarbe gezeichnet; Figuren werden noch nicht dargestellt. Die Rechtecke verwenden eine feste Größe von 62 × 62 Pixeln, während ihre Position aus der aktuellen Panel-Breite und -Höhe berechnet wird.

### `chessgui()`

Erstellt das Hauptfenster mit dem Titel „Chess“ und ein Startpanel mit zwei Buttons:
- `1v1`
- `Bot`

Beim Klick auf einen der Buttons wird eine Meldung in der Konsole ausgegeben, das Startpanel ausgeblendet und das `ChessBoard`-Panel zum Fenster hinzugefügt.

**Aktueller Stand:** Beide Buttons führen denselben sichtbaren Ablauf aus. Der Bot-Modus besitzt noch keine eigene Spiel- oder Gegnerlogik. Das Brett wird zunächst unsichtbar angelegt und erst nach einem Button-Klick angezeigt.

### `bot()`

Enthält derzeit nur zwei Schleifen über die Brettkoordinaten und erzeugt darin jeweils ein `Color`-Objekt. Die Funktion verändert weder das Brett noch führt sie einen Schachzug aus. Sie ist daher aktuell ein Platzhalter.

## Aktueller Funktionsumfang und Grenzen

- Das Brett kann mit einer einfachen Startaufstellung initialisiert werden.
- Die Brettdaten können in der Konsole ausgegeben werden.
- Eine Swing-Oberfläche mit Modusauswahl und farbigen Brettfeldern ist vorhanden.
- Eine Darstellung der Schachfiguren, Zugausführung, Zugvalidierung, Schachregeln und eine funktionierende Bot-KI sind in den beschriebenen Dateien noch nicht implementiert.
- Die Auswahl „1v1“ und „Bot“ unterscheidet sich aktuell noch nicht im Verhalten.

Diese Beschreibung dokumentiert den vorhandenen Code und behauptet keine Funktionen, die noch nicht implementiert sind.
