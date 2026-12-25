package de.uni_bremen.pi2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test-Klasse für die Klasse {@link Sort}.
 */

public class SortTest {
    /**
     * Leeres Array soll ohne Fehler durchlaufen werden.
     * Die for-Schleife startet bei i = 1, also passiert bei
     * leere Array gar nichts.
     */
    @Test
    void insertionSort_leeresArray() {
        Integer[] a = {};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{}, a);
    }

    /**
     * Ein Array mit einem Element ist schon sortiert.
     * Die for-Schleife läuft nicht, da i = 1 nicht kleiner
     * als a.length = 1 ist.
     */
    @Test
    void insertionSort_einElement() {
        Integer[] a = {42};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{42}, a);
    }

    /**
     *  ich habe Das Beispiel aus Folie 07 :
     * [5, 2, 3, 1, 4] wird sortiert zu [1, 2, 3, 4, 5].
     * <p>
     * Schritte laut Folie:
     * [5] → [2, 5] → [2, 3, 5] → [1, 2, 3, 5] → [1, 2, 3, 4, 5]
     */
    @Test
    void insertionSort_vorlesungsbeispiel() {
        Integer[] a = {5, 2, 3, 1, 4};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, a);
    }

    /**
     * Fast sortiertes Array bis auf die letzten zwei Elemente
     * Das Array ändert sich wirklich,
     * deshalb kann PIT den Sort Aufruf nicht weglassen.
     * bester Fall O(N) wenn fast sortiert.
     */
    @Test
    void insertionSort_bereitsortiert() {
        Integer[] a = {1, 2, 3, 5, 4};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, a);
    }

    /**
     * Rückwärts sortiertes Array schlechtester Fall laut Folie 7 O(N²).
     * Jedes Element muss ganz nach vorne verschoben werden.
     */
    @Test
    void insertionSort_rueckwaerts() {
        Integer[] a = {5, 4, 3, 2, 1};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, a);
    }

    /**
     * Hier Fast alle Elemente gleich, aber ein Element ist kleiner.
     * So ändert sich das Array wirklich und PIT kann den
     * Sort Aufruf nicht weglassen.
     * in vorlesung Folie 07 Seite alle gleich ist ein Sonderfall.
     */
    @Test
    void insertionSort_alleGleich() {
        Integer[] a = {3, 3, 1, 3};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 3, 3, 3}, a);
    }

    /**
     * Zwei vertauschte Elemente , kleinster nicht-trivialer Fall.
     * System.arraycopy muss genau ein Element verschieben.
     */
    @Test
    void insertionSort_zweiElemente() {
        Integer[] a = {9, 1};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 9}, a);
    }

    /**
     * Stabilitätstest laut Folie 07 :
     * Ein Sortierverfahren ist stabil, wenn es die Reihenfolge von
     * Elementen mit dem gleichen Sortierschlüssel-Wert nicht ändert.
     * <p>
     * Eingabe:  Paar(2,0), Paar(1,1), Paar(2,2), Paar(1,3)
     * Erwartet: Paar(1,1), Paar(1,3), Paar(2,0), Paar(2,2)
     * Das erste 1 (id=1) muss vor dem zweiten 1 (id=3) bleiben.
     * Das erste 2 (id=0) muss vor dem zweiten 2 (id=2) bleiben.
     */
    @Test
    void insertionSort_stabil() {
        Paar[] a = {
                new Paar(2, 0),
                new Paar(1, 1),
                new Paar(2, 2),
                new Paar(1, 3)
        };
        Sort.insertionSort(a);

        // wert und id zusammen prüfen damit PIT nicht eine
        // einzelne Assertion weglassen kann
        assertArrayEquals(
                new String[]{"1:1", "1:3", "2:0", "2:2"},
                new String[]{
                        a[0].wert + ":" + a[0].id,
                        a[1].wert + ":" + a[1].id,
                        a[2].wert + ":" + a[2].id,
                        a[3].wert + ":" + a[3].id
                }
        );
    }

    /**
     * Stabilitätstest mit drei gleichen Elementen.
     * Die Reihenfolge der ids 0, 1, 2 muss erhalten bleiben.
     * <p>
     * findInsertionPoint benutzt element.compareTo(a[mid]) < 0,
     * damit bei Gleichheit nach rechts gesucht wird – das sichert
     * die Stabilität.
     */
    @Test
    void insertionSort_dreiGleicheStabil() {
        Paar[] a = {
                new Paar(1, 0),
                new Paar(1, 1),
                new Paar(1, 2)
        };
        Sort.insertionSort(a);

        assertArrayEquals(
                new int[]{0, 1, 2},
                new int[]{a[0].id, a[1].id, a[2].id}
        );
    }

    /**
     * Strings funktionieren weil String Comparable implementiert.
     */
    @Test
    void insertionSort_strings() {
        String[] a = {"Banane", "Apfel", "Zitrone", "Erdbeere"};
        Sort.insertionSort(a);
        assertArrayEquals(
                new String[]{"Apfel", "Banane", "Erdbeere", "Zitrone"},
                a
        );
    }

    /**
     * Größeres Array rückwärts sortiert.
     * Testet ob System.arraycopy auch für viele Elemente korrekt
     * die Elemente nach rechts verschiebt.
     */
    @Test
    void insertionSort_grossesArray() {
        int n = 10;
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) {
            a[i] = n - i;
        }
        Sort.insertionSort(a);
        assertArrayEquals(
                new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                a
        );
    }

    /**
     * Vier Elemente in zufälliger Reihenfolge.
     * Testet ob die Einfügestelle in der Mitte korrekt berechnet wird.
     */
    @Test
    void insertionSort_vierElemente() {
        Integer[] a = {4, 3, 1, 2};
        Sort.insertionSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4}, a);
    }

    // ================================================================
    // Aufgabe 2 – quickSort
    // ================================================================

    /**
     * Leeres Array . quickSort prüft a.length > 0 zuerst.
     * Bei leerem Array passiert gar nichts.
     * Tötet Mutant: a.length > 0 wird zu a.length >= 0,
     * denn dann würde quickSort(a, 0, -1) aufgerufen werden,
     * was zwar nicht abstürzt aber falsch wäre.
     */
    @Test
    void quickSort_leeresArray() {
        Integer[] a = {};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{}, a);
    }

    /**
     * Ein Element , selectPivot bekommt bottom == top,
     * die Schleife läuft von bottom+1 bis top inklusiv,
     * also genau einmal, findet kein verschiedenes Element,
     * gibt null zurück → fertig.
     * Tötet Mutant: a.length - 1 wird zu a.length + 1.
     */
    @Test
    void quickSort_einElement() {
        Integer[] a = {7};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{7}, a);
    }

    /**
     * Zwei vertauschte Elemente , swap muss genau einmal
     * aufgerufen werden.
     */
    @Test
    void quickSort_zweiElemente() {
        Integer[] a = {9, 1};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 9}, a);
    }

    /**
     * Zwei gleiche Elemente , selectPivot gibt null zurück,
     * kein rekursiver Aufruf nötig.
     */
    @Test
    void quickSort_zweiGleiche() {
        Integer[] a = {3, 1};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 3}, a);
    }

    /**
     * Das Beispiel direkt aus Folie 08 Seite 6:
     * [7, 4, 1, 9, 0, 2, 5, 4, 8, 3] → [0, 1, 2, 3, 4, 4, 5, 7, 8, 9]
     * <p>
     * Pivot = 7 (erstes ≠ zweites Element, größeres der beiden).
     * Nach Aufteilung steht 7 an seiner endgültigen Position.
     */
    @Test
    void quickSort_vorlesungsbeispiel() {
        Integer[] a = {7, 4, 1, 9, 0, 2, 5, 4, 8, 3};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{0, 1, 2, 3, 4, 4, 5, 7, 8, 9}, a);
    }

    /**
     * Fast sortiertes Array  nur die letzten zwei Elemente vertauscht.
     * Folie 08  beim alten Quicksort war das der schlechteste Fall.
     * Mit selectPivot wird das Problem vermieden.
     */
    @Test
    void quickSort_bereitsortiert() {
        Integer[] a = {1, 2, 3, 5, 4};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, a);
    }

    /**
     * Rückwärts sortiertes Array.
     */
    @Test
    void quickSort_rueckwaerts() {
        Integer[] a = {5, 4, 3, 2, 1};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, a);
    }

    /**
     * Fast alle gleich, ein Element kleiner.
     * selectPivot findet einen Unterschied und sortiert korrekt.
     * und selectPivot gibt null wenn alle gleich.
     */
    @Test
    void quickSort_alleGleich() {
        Integer[] a = {4, 4, 1, 4, 4};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 4, 4, 4, 4}, a);
    }

    /**
     * Viele Duplikate . zwei verschiedene Werte gemischt.
     */
    @Test
    void quickSort_vieleDuplikate() {
        Integer[] a = {2, 1, 2, 1, 2, 1, 2};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 1, 1, 2, 2, 2, 2}, a);
    }

    /**
     * Strings funktionieren weil String Comparable implementiert.
     */
    @Test
    void quickSort_strings() {
        String[] a = {"Banane", "Apfel", "Zitrone", "Erdbeere"};
        Sort.quickSort(a);
        assertArrayEquals(
                new String[]{"Apfel", "Banane", "Erdbeere", "Zitrone"},
                a
        );
    }

    /**
     * Drei Elemente in zufälliger Reihenfolge.
     * Tötet viele Mutanten in quickSort und selectPivot.
     */
    @Test
    void quickSort_dreiElemente() {
        Integer[] a = {3, 1, 2};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3}, a);
    }

    /**
     * Acht Elemente die viele Vertauschungen brauchen.
     * Testet ob beide rekursiven Aufrufe quickSort(bottom, j)
     * und quickSort(i, top) korrekt funktionieren.
     */
    @Test
    void quickSort_vieleVertauschungen() {
        Integer[] a = {8, 1, 6, 2, 5, 3, 7, 4};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8}, a);
    }

    /**
     * Zehn Elemente rückwärts , testet ob die Aufteilung für
     * größere Arrays korrekt funktioniert.
     */
    @Test
    void quickSort_grossesArray() {
        int n = 10;
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) {
            a[i] = n - i;
        }
        Sort.quickSort(a);
        assertArrayEquals(
                new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                a
        );
    }

    /**
     * Fast alle gleich, ein Element am Anfang kleiner.
     * selectPivot durchläuft alle Elemente und findet den Unterschied.
     */
    @Test
    void quickSort_grossesArrayAlleGleich() {
        int n = 20;
        Integer[] a = new Integer[n];
        Integer[] erwartet = new Integer[n];
        a[0] = 1;
        erwartet[0] = 1;
        for (int i = 1; i < n; i++) {
            a[i] = 42;
            erwartet[i] = 42;
        }
        Sort.quickSort(a);
        assertArrayEquals(erwartet, a);
    }

    /**
     * Negative Zahlen funktionieren weil Integer.compareTo
     * auch negative Werte korrekt vergleicht.
     */
    @Test
    void quickSort_negativZahlen() {
        Integer[] a = {-1, -5, -3, -2, -4};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{-5, -4, -3, -2, -1}, a);
    }

    /**
     * Zwei verschiedene Werte abwechselnd.
     * Testet ob selectPivot das größere der beiden zurückgibt:
     * comparison > 0 ? a[i] : a[bottom].
     */
    @Test
    void quickSort_zweiVerschiedeneWerte() {
        Integer[] a = {1, 3, 1, 3, 1, 3};
        Sort.quickSort(a);
        assertArrayEquals(new Integer[]{1, 1, 1, 3, 3, 3}, a);
    }


    // ================================================================
    // Hilfsklasse für Stabilitätstests
    // ================================================================

    /**
     * Hilfsklasse mit Sortierschlüssel (wert) und ursprünglicher
     * Position (id) im Array.
     * <p>
     * Mit dieser Klasse kann man prüfen ob Elemente mit gleichem
     * wert ihre ursprüngliche Reihenfolge über id behalten haben.
     */
    private static class Paar implements Comparable<Paar> {
        /**
         * Der Sortierschlüssel.
         */
        final int wert;

        /**
         * Die ursprüngliche Position im Array.
         */
        final int id;

        /**
         * Erstellt ein neues Paar.
         *
         * @param wert der Sortierschlüssel
         * @param id   die ursprüngliche Position
         */
        Paar(final int wert, final int id) {
            this.wert = wert;
            this.id = id;
        }

        /**
         * Vergleicht nur nach wert, nicht nach id.
         *
         * @param andere das andere Paar
         * @return negativ wenn kleiner, 0 wenn gleich, positiv wenn größer
         */
        @Override
        public int compareTo(final Paar andere) {
            return Integer.compare(this.wert, andere.wert);
        }

        /**
         * Lesbare Darstellung für Fehlermeldungen.
         *
         * @return String in der Form wert:id
         */
        @Override
        public String toString() {
            return wert + ":" + id;
        }
    }
}