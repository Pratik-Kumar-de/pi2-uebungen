package de.uni_bremen.pi2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class DoodlePPTest {
    /**
     * Testet das Verteilen von 50 Studierenden auf 5 Tutorien der Kapazität 10.
     */
    @Test
    public void test5TutorialsOf10() {
        final boolean[][] studentAvailabilities = {
                {false, true, true, true, true},
                {true, true, true, false, true},
                {false, true, true, true, true},
                {true, true, true, false, true},
                {true, true, true, true, true},
                {false, true, true, false, true},
                {false, false, false, false, true},
                {false, true, false, true, false},
                {true, true, true, true, false},
                {false, false, false, false, true},
                {false, false, false, true, true},
                {true, true, false, false, true},
                {true, true, true, true, true},
                {false, true, true, true, false},
                {false, true, true, false, true},
                {true, true, false, true, false},
                {true, true, true, true, true},
                {false, true, false, false, true},
                {false, false, true, true, true},
                {false, true, true, true, false},
                {true, false, true, true, true},
                {true, false, true, false, true},
                {true, false, true, true, true},
                {true, false, false, true, false},
                {true, true, true, false, false},
                {false, true, true, false, true},
                {false, true, true, false, false},
                {true, true, true, true, true},
                {true, false, true, true, true},
                {false, true, false, true, false},
                {true, false, true, true, false},
                {true, false, true, true, true},
                {false, true, false, true, false},
                {false, false, true, true, true},
                {false, true, false, true, true},
                {false, true, true, false, true},
                {false, true, true, true, true},
                {true, true, true, true, true},
                {true, true, false, true, true},
                {true, true, true, true, true},
                {true, false, false, true, true},
                {true, true, false, true, false},
                {false, true, true, true, false},
                {true, false, true, true, true},
                {true, true, true, false, true},
                {false, true, false, true, false},
                {false, true, false, true, true},
                {false, true, true, false, false},
                {true, true, false, true, false},
                {true, true, false, false, true},
        };

        final int[] tutorialCapacities = {10, 10, 10, 10, 10};
        final int[] tutorialCapacitiesLeft = tutorialCapacities.clone();

        final int[] tutorialOfStudents = DoodlePP.distribute(clone(studentAvailabilities), tutorialCapacitiesLeft);

        assertNotNull(tutorialOfStudents);
        assertEquals(studentAvailabilities.length, tutorialOfStudents.length);
        int restSum = 0;
        for (int c : tutorialCapacitiesLeft) restSum += c;
        assertEquals(0, restSum);

        checkDistribution(studentAvailabilities, tutorialCapacities, tutorialCapacitiesLeft, tutorialOfStudents);
    }

    /**
     * Testet das Verteilen von 70 Studierenden auf 7 Tutorien der Kapazität 10.
     */
    @Test
    public void test7TutorialsOf10() {
        final boolean[][] studentAvailabilities = {
                {true, true, true, true, true, true, false},
                {true, true, true, false, false, true, true},
                {false, true, false, false, false, false, false},
                {false, true, false, false, true, true, false},
                {false, false, false, false, true, true, true},
                {false, true, false, false, false, false, false},
                {true, true, false, true, false, false, false},
                {true, true, true, false, true, false, false},
                {false, false, false, false, false, true, false},
                {true, true, false, false, false, false, false},
                {true, false, false, false, false, true, true},
                {false, true, false, false, true, true, true},
                {false, true, false, true, false, false, true},
                {true, false, false, true, true, false, true},
                {false, false, true, false, false, false, false},
                {true, true, true, true, true, true, true},
                {true, false, false, false, true, true, true},
                {false, false, true, false, false, false, false},
                {false, true, false, true, true, false, false},
                {false, false, true, false, true, false, false},
                {false, false, false, false, false, true, true},
                {true, true, true, true, true, true, false},
                {true, false, false, false, false, false, false},
                {false, false, false, true, false, true, true},
                {true, false, true, true, false, false, false},
                {false, false, false, true, true, true, false},
                {true, true, false, true, false, true, false},
                {true, false, true, true, false, true, true},
                {true, false, false, false, true, false, true},
                {true, true, true, false, true, false, false},
                {true, true, true, false, false, false, true},
                {true, false, false, false, true, false, false},
                {true, true, true, false, true, false, false},
                {true, false, false, true, false, true, true},
                {true, true, false, false, true, false, true},
                {false, false, false, true, false, false, true},
                {false, false, true, false, false, false, true},
                {true, false, true, false, false, true, true},
                {false, false, true, false, false, true, false},
                {true, false, false, false, false, true, false},
                {true, true, true, true, false, true, false},
                {false, false, true, true, false, false, false},
                {true, true, true, false, true, false, true},
                {true, true, true, false, true, true, true},
                {true, false, false, true, false, false, true},
                {false, false, false, true, false, false, true},
                {true, false, false, false, true, false, false},
                {false, false, true, false, false, true, false},
                {false, true, false, false, false, false, false},
                {true, true, true, false, false, true, false},
                {true, true, false, true, false, true, true},
                {false, true, false, false, false, true, true},
                {true, false, false, false, true, true, true},
                {false, false, false, true, true, false, false},
                {true, false, true, false, false, true, false},
                {false, true, false, false, true, false, true},
                {false, false, false, true, false, false, false},
                {false, false, true, false, true, false, false},
                {true, false, true, true, true, false, true},
                {false, false, false, false, false, true, false},
                {true, true, true, false, false, true, false},
                {true, true, true, true, true, true, false},
                {true, false, true, false, true, true, true},
                {true, true, true, true, false, true, true},
                {false, true, true, true, true, false, false},
                {false, true, true, false, true, true, true},
                {false, true, false, false, true, false, true},
                {true, false, false, false, false, true, true},
                {true, false, true, true, false, true, true},
                {true, false, false, true, false, true, false},
        };

        final int[] tutorialCapacities = {10, 10, 10, 10, 10, 10, 10};
        final int[] tutorialCapacitiesLeft = tutorialCapacities.clone();

        final int[] tutorialOfStudents = DoodlePP.distribute(clone(studentAvailabilities), tutorialCapacitiesLeft);
        assertNotNull(tutorialOfStudents);
        assertEquals(studentAvailabilities.length, tutorialOfStudents.length);
        int restSum = 0;
        for (int c : tutorialCapacitiesLeft) restSum += c;
        assertEquals(0, restSum);

        checkDistribution(studentAvailabilities, tutorialCapacities, tutorialCapacitiesLeft, tutorialOfStudents);
    }


    /**
     * Testet das Verteilen von 100 Studierenden auf 10 Tutorien der Kapazität 10.
     * Dieser Test wird aktuell ignoriert.
     */
    @Disabled
    @Test
    public void test10TutorialsOf10() {
        final boolean[][] studentAvailabilities = {
                {true, true, true, true, false, true, false, false, false, false},
                {true, false, false, true, true, true, true, true, true, true},
                {false, true, false, true, false, true, false, false, true, true},
                {true, true, false, true, true, false, false, true, true, true},
                {false, true, true, false, false, true, true, false, true, true},
                {true, true, true, true, false, true, true, true, true, true},
                {true, false, true, true, false, true, true, true, true, false},
                {true, false, true, false, true, true, false, true, true, true},
                {true, true, true, true, true, true, true, false, false, false},
                {true, true, true, true, true, true, false, false, true, true},
                {true, true, true, false, true, true, true, true, true, true},
                {true, true, false, true, true, true, true, false, true, true},
                {true, true, true, false, true, false, true, false, true, true},
                {false, true, false, false, true, true, false, true, true, true},
                {true, true, true, false, true, true, true, true, true, true},
                {false, true, true, true, true, true, false, true, true, true},
                {true, true, true, false, true, false, false, true, false, false},
                {true, true, true, true, true, true, true, true, true, true},
                {true, true, false, true, false, true, false, false, true, true},
                {true, false, true, true, true, false, true, false, true, true},
                {false, true, false, true, true, true, true, false, true, true},
                {true, true, true, true, true, true, false, true, true, true},
                {true, false, false, false, true, false, true, false, false, false},
                {true, false, false, true, true, true, false, false, true, true},
                {true, true, false, true, true, false, false, true, true, true},
                {true, false, true, true, true, true, true, true, true, true},
                {false, true, false, true, false, true, false, false, true, false},
                {true, true, true, true, false, true, true, false, false, false},
                {false, false, true, true, true, true, true, false, true, true},
                {false, true, true, false, true, true, false, true, true, true},
                {true, true, false, false, true, true, true, true, true, false},
                {true, true, true, false, true, true, true, true, true, true},
                {true, true, true, true, false, true, false, true, true, true},
                {true, true, false, false, true, true, false, false, true, true},
                {true, false, true, false, true, true, true, true, true, true},
                {true, true, true, true, false, false, true, true, true, true},
                {true, true, true, true, true, true, false, true, true, true},
                {true, true, false, false, true, false, false, true, true, true},
                {false, false, true, false, true, true, true, false, false, true},
                {true, true, false, true, true, true, true, true, true, true},
                {true, false, true, true, false, false, true, false, false, true},
                {false, true, false, false, true, true, false, true, false, true},
                {true, true, true, true, true, true, false, true, true, true},
                {false, true, true, true, true, false, true, false, true, true},
                {true, true, true, false, false, false, false, false, false, false},
                {true, true, true, false, false, true, false, false, true, true},
                {true, true, true, true, true, true, true, true, true, true},
                {false, false, true, false, false, false, false, false, true, false},
                {true, true, true, false, true, true, true, true, true, false},
                {true, true, true, true, false, false, true, true, true, true},
                {true, true, true, true, true, true, true, true, true, true},
                {false, false, true, false, false, false, true, true, true, false},
                {true, true, true, false, false, false, true, true, true, false},
                {false, true, false, false, false, true, true, true, true, false},
                {true, true, false, true, true, false, false, false, false, true},
                {true, true, true, false, false, true, true, true, true, true},
                {true, true, true, false, false, true, true, false, true, false},
                {false, false, true, true, false, true, true, false, false, true},
                {true, true, true, true, true, true, true, true, true, false},
                {true, false, false, false, true, true, true, false, true, false},
                {true, false, true, false, true, true, false, false, true, true},
                {true, true, true, true, false, false, true, false, false, true},
                {true, true, true, true, true, true, true, false, false, true},
                {true, false, false, false, false, true, false, false, false, true},
                {true, true, false, false, true, true, false, true, false, true},
                {true, false, true, true, true, true, true, true, false, false},
                {true, true, true, false, false, true, false, true, true, true},
                {true, true, false, true, true, false, true, true, true, true},
                {true, true, false, true, true, true, true, true, true, false},
                {false, true, true, true, false, false, false, true, false, true},
                {true, true, false, false, false, true, false, true, true, true},
                {false, false, true, true, true, false, false, true, true, true},
                {false, true, false, true, false, true, false, true, true, false},
                {true, true, false, true, false, true, true, false, false, true},
                {true, true, false, true, true, false, true, true, true, true},
                {true, true, true, false, true, false, false, false, true, false},
                {true, false, false, false, true, false, true, true, true, false},
                {true, true, true, true, false, true, true, true, true, false},
                {true, true, true, false, true, true, true, false, false, true},
                {true, true, false, true, true, false, true, false, false, true},
                {true, false, true, false, true, false, true, true, true, true},
                {true, true, false, true, true, false, false, true, true, true},
                {true, true, true, true, true, true, false, true, true, true},
                {true, true, true, true, false, true, false, true, true, false},
                {true, true, false, true, true, true, true, false, true, false},
                {true, false, true, false, false, false, true, true, true, true},
                {true, true, false, true, true, true, true, true, true, true},
                {false, false, true, true, true, true, true, true, true, true},
                {true, false, false, true, false, true, false, false, false, true},
                {true, true, false, true, true, true, false, true, true, true},
                {false, true, true, true, false, true, true, true, true, false},
                {true, true, true, false, true, false, false, false, true, false},
                {true, true, true, false, true, false, false, false, false, true},
                {false, true, true, false, true, true, false, true, true, true},
                {true, true, true, true, false, true, false, true, true, false},
                {false, false, true, true, true, true, false, true, true, true},
                {false, false, true, true, true, true, false, true, true, false},
                {false, true, true, true, false, true, true, true, true, false},
                {true, true, false, true, false, true, true, true, true, true},
                {true, true, true, true, true, true, false, false, false, false},
        };

        final int[] tutorialCapacities = {10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        final int[] tutorialCapacitiesLeft = tutorialCapacities.clone();

        final int[] tutorialOfStudents = DoodlePP.distribute(clone(studentAvailabilities), tutorialCapacitiesLeft);

        checkDistribution(studentAvailabilities, tutorialCapacities, tutorialCapacitiesLeft, tutorialOfStudents);
    }

    /**
     * Erzeugt eine Kopie eines zweidimensionalen boolean-Arrays. Die Motivation für diese Methode ist,
     * dass es falsch wäre, dieselbe Instanz der Studierendenverfügbarkeiten an die zu testende Methode
     * zu übergeben, mit der später auch die Korrektheit des Ergebnisses geprüft wird, da die Methode
     * die Daten ändern könnte.
     *
     * @param a Das Array, von dem eine tiefe Kopie erzeugt wird.
     * @return Die Kopie.
     */
    private boolean[][] clone(final boolean[][] a) {
        return Arrays.stream(a).map(boolean[]::clone).toArray(boolean[][]::new);
    }

    /**
     * Überprüft die Korrektheit einer Zuordnung.
     *
     * @param studentAvailabilities  Die Studierendenverfügbarkeiten, wie in der zu testenden Methode
     *                               definiert.
     * @param tutorialCapacities     Die ursprünglichen Kapazitäten der Tutorien.
     * @param tutorialCapacitiesLeft Die nach der Verteilung verbliebenen Kapazitäten der Tutorien.
     * @param tutorialOfStudents     Zuordnung von Studierenden zu Tutorien.
     */
    private void checkDistribution(final boolean[][] studentAvailabilities, final int[] tutorialCapacities,
                                   final int[] tutorialCapacitiesLeft, final int[] tutorialOfStudents) {
        assertNotNull(tutorialOfStudents,
                "Die Methode hat null zurückgegeben, obwohl eine Verteilung möglich ist");
        assertEquals(studentAvailabilities.length, tutorialOfStudents.length,
                "Das Zuweisungs-Array hat die falsche Länge");
        final int[] belegtePlaetze = new int[tutorialCapacities.length];

        for (int s = 0; s < tutorialOfStudents.length; s++) {
            final int t = tutorialOfStudents[s];

            assertTrue(t >= 0 && t < studentAvailabilities[s].length,
                    "Studierende " + s + " wurde Tutorium " + t + " zugewiesen, das außerhalb des gültigen Bereichs liegt");
            
            assertTrue(studentAvailabilities[s][t],
                    "Studierende " + s + " wurde Tutorium " + t + " zugewiesen, hat es aber nicht gewählt");

            belegtePlaetze[t]++;
        }

        for (int t = 0; t < tutorialCapacities.length; t++) {

            assertTrue(belegtePlaetze[t] <= tutorialCapacities[t],
                    "Tutorium " + t + " hat " + belegtePlaetze[t]
                            + " Studierende, aber nur " + tutorialCapacities[t] + " Plätze");

            assertEquals(tutorialCapacities[t] - belegtePlaetze[t], tutorialCapacitiesLeft[t],
                    "Die verbliebene Kapazität von Tutorium " + t + " ist falsch");
        }
    }

    // Eigene Test


    /**
     * Wenn keine Verteilung möglich ist (Studierende hat kein Tutorium gewählt),
     * muss die Methode null zurückgeben.
     */
    @Test
    public void testUnmoeglicheVerteilungGibtNullZurueck() {
        final boolean[][] wahl = {
                {false, false}   // Studierende hat kein Tutorium gewählt
        };
        final int[] kapazitaeten = {5, 5};

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNull(zuweisung,
                "Wenn keine Verteilung möglich ist, muss null zurückgegeben werden");
        assertEquals(5, kapazitaeten[0]);
        assertEquals(5, kapazitaeten[1]);
    }

    /**
     * Alle Tutorien sind bereits voll (Kapazität 0).
     * Auch wenn Studierende sie gewählt haben, muss null zurückgegeben werden.
     */
    @Test
    public void testKeinePlatzKapazitaetGibtNullZurueck() {
        final boolean[][] wahl = {
                {true, true}
        };
        final int[] kapazitaeten = {0, 0};   // beide Tutorien voll

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNull(zuweisung,
                "Alle Tutorien voll – Methode muss null zurückgeben");
        assertEquals(0, kapazitaeten[0]);
        assertEquals(0, kapazitaeten[1]);
    }

    /**
     * Keine Studierenden vorhanden: es wird ein leeres Array zurückgegeben,
     * nicht null. Kapazitäten dürfen sich nicht ändern.
     */
    @Test
    public void testKeineStudierenden() {
        final boolean[][] wahl = {};
        final int[] kapazitaeten = {3, 3};
        final int[] ursprung = kapazitaeten.clone();

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNotNull(zuweisung,
                "Bei keinen Studierenden muss ein leeres Array, nicht null, zurückgegeben werden");
        assertEquals(0, zuweisung.length,
                "Das Zuweisungs-Array muss leer sein");
        assertArrayEquals(ursprung, kapazitaeten,
                "Kapazitäten dürfen sich nicht ändern wenn es keine Studierenden gibt");
        assertEquals(3, kapazitaeten[0]);
        assertEquals(3, kapazitaeten[1]);
    }

    /**
     * Eine Studierende mit genau einer Wahl wird dem einzigen gewählten Tutorium
     * zugewiesen. Die Kapazität dieses Tutoriums sinkt um 1.
     */
    @Test
    public void testEineStudierendeEineWahl() {
        final boolean[][] wahl = {
                {false, true, false}   // nur Tutorium 1 gewählt
        };
        final int[] kapazitaeten = {5, 5, 5};

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNotNull(zuweisung);
        assertEquals(1, zuweisung[0],
                "Studierende muss dem einzigen gewählten Tutorium zugewiesen werden");
        assertEquals(4, kapazitaeten[1],
                "Kapazität des zugewiesenen Tutoriums muss um 1 sinken");
        assertEquals(5, kapazitaeten[0], "Andere Kapazitäten dürfen sich nicht ändern");
        assertEquals(5, kapazitaeten[2], "Andere Kapazitäten dürfen sich nicht ändern");
    }

    /**
     * Jede Studierende darf nur einem Tutorium zugewiesen werden, das sie
     * auch gewählt hat. Und die Summe aller verbliebenen Kapazitäten muss
     * genau um die Anzahl der Studierenden kleiner sein als vorher.
     */
    @Test
    public void testKapazitaetWirdKorrektReduziert() {
        final boolean[][] wahl = {
                {true, true},
                {true, true},
                {true, true}
        };
        final int[] kapazitaeten = {2, 2};
        final int[] ursprung = kapazitaeten.clone();

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNotNull(zuweisung);
        assertEquals(3, zuweisung.length);
        final int restSumme = kapazitaeten[0] + kapazitaeten[1];
        final int ursprungsSumme = ursprung[0] + ursprung[1];
        assertEquals(ursprungsSumme - wahl.length, restSumme,
                "Summe der Restkapazitäten muss um die Anzahl der Studierenden kleiner sein");
        assertEquals(1, restSumme);
    }

    /**
     * Direkter Test des Backtracking Mechanismus:
     * Studierende 0 wird zuerst Tutorium 0 zugewiesen, aber Studierende 1
     * kann nur Tutorium 0 nehmen. Der Algorithmus muss zurückgehen und
     * Studierende 0 auf Tutorium 1 verschieben.
     * Das hat schon direkt dem Fall (a) aus der Aufgabenstellung gegeben
     */
    @Test
    public void testBacktrackingVerschiebtVorherigeStudierende() {
        final boolean[][] wahl = {
                {true, true},
                {true, false}
        };
        final int[] kapazitaeten = {1, 1};
        final int[] ursprung = kapazitaeten.clone();

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNotNull(zuweisung,
                "Gültige Lösung existiert: Studierende 0 zu Tutorium 1, Studierende 1 zu Tutorium 0");
        assertEquals(0, zuweisung[1],
                "Studierende 1 hat nur Tutorium 0 gewählt und muss dort zugewiesen sein");
        assertEquals(1, zuweisung[0],
                "Studierende 0 muss durch Backtracking zu Tutorium 1 verschoben worden sein");
        checkDistribution(wahl, ursprung, kapazitaeten, zuweisung);
    }

    /**
     * Wenn jede Studierende nur ein Tutorium gewählt hat und die Kapazitäten
     * genau passen, ist die Zuweisung eindeutig bestimmt.
     */
    @Test
    public void testEindeutigeZuweisungBeiEinerWahlProStudierende() {
        final boolean[][] wahl = {
                {true, false, false},
                {false, true, false},
                {false, false, true}
        };
        final int[] kapazitaeten = {1, 1, 1};
        final int[] ursprung = kapazitaeten.clone();

        final int[] zuweisung = DoodlePP.distribute(clone(wahl), kapazitaeten);

        assertNotNull(zuweisung);
        assertEquals(0, zuweisung[0], "Studierende 0 muss Tutorium 0 zugewiesen werden");
        assertEquals(1, zuweisung[1], "Studierende 1 muss Tutorium 1 zugewiesen werden");
        assertEquals(2, zuweisung[2], "Studierende 2 muss Tutorium 2 zugewiesen werden");
        checkDistribution(wahl, ursprung, kapazitaeten, zuweisung);
    }
}