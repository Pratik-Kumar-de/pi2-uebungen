package de.uni_bremen.pi2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Iterator;

/**
 * Eine spezialisierte Testklasse für eine Menge mit naiver Selbstanordnung.
 */
public class SetMFTest extends SetTest
{
    /**
     * Liefert eine neue, leere Menge des getesteten Typs
     * für Integer-Werte.
     * @return Eine neue Menge mit naiver Selbstanordnung.
     */
    Set<Integer> emptySet()
    {
        return new SetMF<>();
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
    public void testingMF(){
        SetMF<Integer> test0 = new SetMF<>();
        assertFalse(test0.contains(null));
        assertFalse(test0.contains(0));

        SetMF<Integer> test1 = new SetMF<Integer>();
        test1.add(0);
        test1.add(1);
        assertFalse(test1.contains(2));


        Iterator<Integer> testI =test1.iterator();
        assertEquals(1, testI.next());
        assertEquals(0, testI.next());

        //should move 0 to front
        test1.contains(0);
        assertEquals(0, test1.iterator().next());

        test1.add(2);
        Iterator<Integer> testI2 =test1.iterator();
        assertEquals(2, testI2.next());
        assertEquals(0, testI2.next());
        assertEquals(1, testI2.next());

        //move 0 to front
        test1.contains(0);
        Iterator<Integer> testI3 =test1.iterator();
        assertEquals(0, testI3.next());
        assertEquals(2, testI3.next());
        assertEquals(1, testI3.next());

        //move 1 to front
        test1.add(1);
        Iterator<Integer> testI4 =test1.iterator();
        assertEquals(1, testI4.next());
        assertEquals(0, testI4.next());
        assertEquals(2, testI4.next());
    }

}