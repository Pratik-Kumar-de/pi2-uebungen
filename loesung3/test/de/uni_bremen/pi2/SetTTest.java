package de.uni_bremen.pi2;

import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class SetTTest {

    /**
     * Liefert eine neue, leere Menge des getesteten Typs
     * für Integer-Werte.
     * @return Eine neue Menge mit naiver Selbstanordnung.
     */
    Set<Integer> emptySet()
    {
        return new SetT<>();
    }

    // Ab hier Tests einfügen, die spezifisch NaiveSet<E> testen.
    // Hierfür können insbesondere Iteratoren genutzt werden, da diese
    // die Reihenfolge der Elemente in der Liste widerspiegeln.

    /**
     * Testet als erstes leeres Set
     * als Nächstes, ob die .add Methode richtig funktioniert
     * und zum schluss, ob die Sortierung nach .add und .contains stimmt
     * */
    @Test
    public void testingT(){
        SetT<Integer> test0 = new SetT<>();
        assertFalse(test0.contains(null));
        assertFalse(test0.contains(0));

        SetT<Integer> test1 = new SetT<>();
        test1.add(0);
        assertTrue(test1.contains(0));
        test1.add(1);
        assertFalse(test1.contains(2));

        //testing adding
        Iterator<Integer> testI =test1.iterator();
        assertEquals(1, testI.next());
        assertEquals(0, testI.next());

        //swap 0 and 1
        assertTrue(test1.contains(0));
        assertEquals(0, test1.iterator().next());

        test1.add(2);
        Iterator<Integer> testI2 =test1.iterator();
        assertEquals(2, testI2.next());
        assertEquals(0, testI2.next());
        assertEquals(1, testI2.next());

        //swap 2 & 0
        assertTrue(test1.contains(0));
        Iterator<Integer> testI3 =test1.iterator();
        assertEquals(0, testI3.next());
        assertEquals(2, testI3.next());
        assertEquals(1, testI3.next());

        //swap 2 & 1
        assertTrue(test1.contains(1));
        Iterator<Integer> testI4 =test1.iterator();
        assertEquals(0, testI4.next());
        assertEquals(1, testI4.next());
        assertEquals(2, testI4.next());

        //swap 0 & 1
        assertTrue(test1.contains(1));
        Iterator<Integer> testI5 =test1.iterator();
        assertEquals(1, testI5.next());
        assertEquals(0, testI5.next());
        assertEquals(2, testI5.next());

        //checks ob elemente an oberste Stelle bleiben
        assertTrue(test1.contains(1));
        assertEquals(1, test1.iterator().next());

        //testet letztes Element in größeren Set .contains(2) sollte letztes element sein
        test1.add(3);
        test1.add(4);
        test1.add(5);
        assertTrue(test1.contains(2));
    }
}
