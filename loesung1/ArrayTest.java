package de.uni_bremen.pi2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testklasse für die Klasse Array.
 * Ich habe hier Test geschrieben.
 */
class ArrayTest {
    /**
     * Ich prüfe, ob der Konstruktor die richtige Kapazität setzt.
     */
    @Test
    void konstruktorSetztRichtigeKapazitaet() {
        final Array<Integer> arr = new Array<>(5);
        assertEquals(5, arr.capacity());
    }

    /**
     * Am Anfang soll die Größe 0 sein, weil ich noch nichts geschrieben habe
     */
    @Test
    void konstruktorSetztGroesseAufNull() {
        final Array<Integer> arr = new Array<>(5);
        assertEquals(0, arr.size());
    }

    /**
     * Ich prüfe, ob eine Kapazität von 0 erlaubt ist.
     */
    @Test
    void konstruktorMitNullKapazitaetIstErlaubt() {
        final Array<Integer> arr = new Array<>(0);
        assertEquals(0, arr.capacity());
        assertEquals(0, arr.size());
    }

    /**
     * Bei negative Kapazität soll eine IllegalArgumentException kommen.
     */
    @Test
    void konstruktorMitNegativerKapazitaetWirftException() {
        assertThrows(IllegalArgumentException.class, () -> new Array<>(-1));
    }

    /**
     * Ich prüfe hier, ob set und get zusammen funktionieren.
     */
    @Test
    void setUndGetFunktionieren() {
        final Array<String> arr = new Array<>(5);
        arr.set(0, "hallo");
        assertEquals("hallo", arr.get(0));
    }

    /**
     * Nach dem Schreiben an Index 2 muss die Grösse 3 sein.
     */
    @Test
    void setAktualisiertGroesse() {
        final Array<String> arr = new Array<>(5);
        arr.set(2, "test");
        assertEquals(3, arr.size());
    }

    /**
     * Die Größe darf nicht kleiner werden, wenn ich an einen kleineren Index schreibe.
     */
    @Test
    void setVerkleinertGroesseNicht() {
        final Array<String> arr = new Array<>(5);
        arr.set(4, "a");
        arr.set(1, "b");
        assertEquals(5, arr.size());
    }

    /**
     * Hier Elemente soll null sein, die nie gesetzt wurden.
     */
    @Test
    void nichtGesetzteElementeSindNull() {
        final Array<String> arr = new Array<>(5);
        arr.set(4, "x");
        assertNull(arr.get(0));
    }

    /**
     * Wenn ich ausserhalb der Kapazität schreibe, soll der Puffer groesser werden.
     */
    @Test
    void setAusserhalbKapazitaetVergroessertPuffer() {
        final Array<Integer> arr = new Array<>(4);
        arr.set(10, 99);
        assertEquals(99, arr.get(10));
    }

    /**
     * Die Kapazitaet wächst in Zweierpotenzen..
     * Startkapazitaet 4, Index 10 ergibt neues Kapazitaet 16.
     */
    @Test
    void kapazitaetWaechstInZweierpotenzen() {
        final Array<Integer> arr = new Array<>(4);
        arr.set(10, 1);
        assertEquals(16, arr.capacity());
    }

    /**
     * wenn der Puffer waächst, müssen Alte Daten erhalten zu bleiben
     */
    @Test
    void altesDatenBleibenBeimWachsenErhalten() {
        final Array<String> arr = new Array<>(4);
        arr.set(0, "behalte mich");
        arr.set(10, "neu");
        assertEquals("behalte mich", arr.get(0));
    }

    /**
     * Auch hier ein leeres Array mit Kapazitaät 0 soll wachsen können.
     */
    @Test
    void arrayMitNullKapazitaetKannWachsen() {
        final Array<Integer> arr = new Array<>(0);
        arr.set(0, 42);
        assertEquals(42, arr.get(0));
    }

    /**
     * Ein negativer Index bei set soll eine Exception werfen.
     */
    @Test
    void setMitNegativemIndexWirftException() {
        final Array<Integer> arr = new Array<>(5);
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> arr.set(-1, 10));
    }

    /**
     * Ein negativer Index bei get soll auch eine Exception werfen.
     */
    @Test
    void getMitNegativemIndexWirftException() {
        final Array<Integer> arr = new Array<>(5);
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> arr.get(-1));
    }

    /**
     * get wirft eine Exception,wenn der Index groesser als size ist.
     */
    @Test
    void getAusserhalbGroesseWirftException() {
        final Array<Integer> arr = new Array<>(5);
        arr.set(2, 10);
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> arr.get(3));
    }

    /**
     * Ich prüfe, ob der Iterator alle Elemente durchläuft.
     */
    @Test
    void iteratorDurchlaeuftAlleElemente() {
        final Array<Integer> arr = new Array<>(3);
        arr.set(0, 10);
        arr.set(1, 20);
        arr.set(2, 30);

        int summe = 0;
        for (final Integer val : arr) {
            summe += val;
        }
        assertEquals(60, summe);
    }

    /**
     * der Iterator soll bei leerem Array nichts machen.
     */
    @Test
    void iteratorBeiLeeremArrayTutNichts() {
        final Array<Integer> arr = new Array<>(5);
        int zaehler = 0;
        for (final Integer val : arr) {
            zaehler++;
        }
        assertEquals(0, zaehler);
    }

    /**
     * Der Iterator soll nur bis zur Größe gehen, nicht bis zur Kapazität.
     * Kapazität ist 5, Größe ist 2, also nur 2 Elemente.
     */
    @Test
    void iteratorRespectiertGroesse() {
        final Array<String> arr = new Array<>(5);
        arr.set(0, "a");
        arr.set(1, "b");

        int zaehler = 0;
        for (final String s : arr) {
            zaehler++;
        }
        assertEquals(2, zaehler);
    }

    /**
     * Wenn der Index genau gleich der Kapazität ist, muss der Puffer wachsen.
     */
    @Test
    void setAnGrenzeKapazitaetVergroessertPuffer() {
        final Array<Integer> arr = new Array<>(4);
        arr.set(4, 99);
        assertEquals(99, arr.get(4));
        assertEquals(8, arr.capacity());
    }

    /**
     * Wenn index + 1 genau gleich size ist, soll size nicht verändert werden.
     */
    @Test
    void setMitGleichgroessemIndexAendertSizeNicht() {
        final Array<Integer> arr = new Array<>(5);
        arr.set(3, 10);
        assertEquals(4, arr.size());
        arr.set(3, 20);
        assertEquals(4, arr.size());
    }

    /**
     * Wenn index + 1 gleich der aktuellen size ist, soll size nicht erhöht werden.
     */
    @Test
    void setAnIndexGleichSizeAendertSizeNicht() {
        final Array<Integer> arr = new Array<>(5);
        arr.set(2, 10);
        assertEquals(3, arr.size());
        arr.set(2, 99);
        assertEquals(3, arr.size());
        arr.set(1, 50);
        assertEquals(3, arr.size());
    }

    /**
     * Wenn index + 1 genau gleich size ist, darf size nicht erhöht werden.
     * Das tötet die ConditionalsBoundary-Mutation auf index+1 > size.
     */
    @Test
    void setWennIndexPlusEinsGleichSizeBleibtSizeGleich() {
        final Array<Integer> arr = new Array<>(5);
        arr.set(2, 10);  // size = 3
        arr.set(1, 99);  // index+1 = 2, size = 3 → size darf NICHT auf 2 sinken
        assertEquals(3, arr.size());
    }
}

