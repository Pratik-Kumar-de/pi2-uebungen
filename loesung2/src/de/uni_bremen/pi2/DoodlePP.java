package de.uni_bremen.pi2;

import java.util.Arrays;

public class DoodlePP {
    /**
     * Die Methode berechnet für eine Menge von Studierenden eine Zuordnung zu einer Menge von Tutorien.
     * Jede Studierende kann nur genau einem Tutorium zugewiesen werden. Studierende geben an, welche
     * Tutorien für sie überhaupt infrage kommen und können nur diesen Tutorien zugewiesen werden.
     * Studierende werden anhand ihres Indexes im ersten Parameter der Methode identifiziert und Tutorien
     * anhand ihres Indexes im zweiten Parameter identifiziert, d.h. beides sind eigentlich nur Zahlen.
     *
     * @param studentAvailabilities Das zweidimensionale Array enthält für jede Studierende (1. Dimension),
     *                              an welchen Tutorien sie teilnehmen könnte (2. Dimension). Die Reihenfolge der zweiten
     *                              Dimension entspricht der Reihenfolge im nächsten Parameter.
     * @param tutorialCapacities    Enthält für jedes Tutorium, wie viele Plätze es gibt. Die Methode
     *                              aktualisiert die Einträge, so dass auch nach dem Aufruf noch vermerkt, wie viele Plätze
     *                              dann noch pro Tutorium verfügbar sind.
     * @return Ein Array, in dem für jede Studierende steht, welchem Tutorium sie zugeordnet wurde. Gab
     * es keine Lösung, wird null zurückgegeben.
     */
    public static int[] distribute(final boolean[][] studentAvailabilities, final int[] tutorialCapacities) {
    final int anzahlStudierende = studentAvailabilities.length;
    final int anzahlTutorien = tutorialCapacities.length;

    final int[] zuweisung = new int[anzahlStudierende];
    for (int s = 0; s < anzahlStudierende; s++) {
        zuweisung[s] = -1; // noch keinem Tutorium zugeordnet
    }

    int s = 0;
    while (s < anzahlStudierende) {

        zuweisung[s] = zuweisung[s] + 1;

        // Fall a): maximale Tutoriumsnummer überschritten → Backtracking
        if (zuweisung[s] >= anzahlTutorien) {

            // aktuelle Studierende kann nicht untergebracht werden
            zuweisung[s] = -1;

            // keine vorherige Studierende → keine Verteilung möglich
            if (s == 0) {
                return null;
            }

            // zurück zur vorherigen Studierenden
            s = s - 1;

            if (zuweisung[s] >= 0) {
                tutorialCapacities[zuweisung[s]]++;
            }

            continue;
        }

        // Fall b) und c):
        // b) gewählt und Platz → zuordnen und zur nächsten Studierenden
        // c) nicht gewählt oder voll → Schleife läuft weiter, probiert nächstes Tutorium
        if (studentAvailabilities[s][zuweisung[s]]
                && tutorialCapacities[zuweisung[s]] > 0) {

            tutorialCapacities[zuweisung[s]]--;
            s++;
        }
    }

    return zuweisung;
}
}
