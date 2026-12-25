# Praktische Informatik 2 (Uni Bremen, 2026)

Das sind meine Übungsaufgaben aus dem Modul Praktische Informatik 2.
Es sind Uni-Übungen und kein fertiges Programm.

Ich habe die Aufgaben zusammen mit einem Kommilitonen gemacht.
Bei Blatt 1 bis 4 hat einer den Code geschrieben und der andere die Tests.
Bei Blatt 5 gab es diese Trennung nicht.

## Die Aufgaben

- `loesung1`: Ein Array, das größer wird, wenn man hinter das Ende schreibt.
  Ich habe die Klasse geschrieben.
- `loesung2`: Studierende werden mit Backtracking auf Tutorien verteilt.
  Ich habe die Tests geschrieben.
- `loesung3`: Mengen als verkettete Listen. Gesuchte Elemente rücken je nach
  Strategie nach vorne. Ich habe die vier Klassen geschrieben.
- `loesung4`: Insertion Sort mit binärer Suche und Quicksort.
  Ich habe die Tests geschrieben.
- `loesung5`: Eine Prüfung, ob ein Baum ein gültiger Rot-Schwarz-Baum ist.

Einige Klassen waren vom Kurs vorgegeben. Die Kommentare sind auf Deutsch.

## Starten

Es gibt keine main-Methode. Man startet die Tests.

Man braucht ein JDK (ich habe 21 benutzt) und JUnit 5. In IntelliJ:

1. Einen `loesung`-Ordner öffnen.
2. `src` als Sources Root und `test` als Test Sources Root markieren.
   Bei `loesung1` liegen die Dateien direkt im Ordner.
3. JUnit 5 hinzufügen.
4. Rechtsklick auf eine Testklasse, dann Run.

Ein Test in `loesung3` (`SetFCTest`) schlägt noch fehl. In `loesung2` ist ein
Test deaktiviert, weil das Backtracking dort viel zu lange dauert.

## Meine Punkte

| Blatt | Mein Teil | Punkte von 100 |
|---|---|---|
| 1 | Code | 95 |
| 2 | Tests | 97,5 |
| 3 | Code | 95 |
| 4 | Tests | 90 |
| 5 | gemeinsam | 76 |

## Was ich gelernt habe

Ich habe gelernt, wie man eine generische Klasse in Java schreibt. Bei den
Listen musste ich die Knoten umhängen und nicht nur die Werte tauschen, das
hat mir beim Verstehen von Referenzen geholfen.

Beim Testen habe ich Randfälle wie leere Arrays geprüft und mit PIT gesehen,
wo meine Tests noch Lücken haben.
