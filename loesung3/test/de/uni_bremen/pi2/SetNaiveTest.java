package de.uni_bremen.pi2;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.Iterator;

/**
 * Eine spezialisierte Testklasse für eine Menge mit naiver Selbstanordnung.
 */
public class SetNaiveTest extends SetTest
{
    /**
     * Liefert eine neue, leere Menge des getesteten Typs 
     * für Integer-Werte.
     * @return Eine neue Menge mit naiver Selbstanordnung.
     */
    Set<Integer> emptySet()
    {
        return new SetNaive<>();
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
    public void testingNaive(){
        SetNaive<Integer> test0 = new SetNaive<>();
        assertFalse(test0.contains(null));
        assertFalse(test0.contains(0));

        SetNaive<Integer> test1 = new SetNaive<Integer>();
        test1.add(0);
        assertTrue(test1.contains(0));
        assertFalse(test1.contains(2));

        test1.add(1);
        assertTrue(test1.contains(1));


        Iterator<Integer> testI =test1.iterator();
        assertEquals(1, testI.next());
        assertEquals(0, testI.next());

        test1.add(0);
        assertEquals(1, test1.iterator().next());

        test1.add(2);
        Iterator<Integer> testI2 =test1.iterator();
        assertEquals(2, testI2.next());
        assertEquals(1, testI2.next());
        assertEquals(0, testI2.next());

        test1.contains(0);
        test1.contains(1);
        Iterator<Integer> testI3 =test1.iterator();
        assertEquals(2, testI3.next());
        assertEquals(1, testI3.next());
        assertEquals(0, testI3.next());
    }

}
