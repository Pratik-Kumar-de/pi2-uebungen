package de.uni_bremen.pi2;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SetFCTest {
    /**
     * Liefert eine neue, leere Menge des getesteten Typs
     * für Integer-Werte.
     * @return Eine neue Menge mit naiver Selbstanordnung.
     */
    Set<Integer> emptySet()
    {
        return new SetFC<>();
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
        SetFC<Integer> test0 = new SetFC<>();
        assertFalse(test0.contains(null));
        assertFalse(test0.contains(0));

        SetFC<Integer> test1 = new SetFC<>();
        test1.add(0);
        test1.add(1);
        assertFalse(test1.contains(2));


        //testing adding
        Iterator<Integer> testI =test1.iterator();
        assertEquals(1, testI.next());
        assertEquals(0, testI.next());

        //contains counter:
        //0 : 1
        //1 : 0
        test1.contains(0);
        assertEquals(0, test1.iterator().next());

        //contains counter:
        //0 : 1
        //1 : 0
        //2 : 0
        test1.add(2);
        Iterator<Integer> testI2 =test1.iterator();
        assertEquals(0, testI2.next());
        assertEquals(2, testI2.next());
        assertEquals(1, testI2.next());

        //contains counter:
        //0 : 2
        //1 : 0
        //2 : 0
        test1.contains(0);
        Iterator<Integer> testI3 =test1.iterator();
        assertEquals(0, testI3.next());
        assertEquals(2, testI3.next());
        assertEquals(1, testI3.next());

        //contains counter:
        //0 : 2
        //1 : 1
        //2 : 0
        test1.contains(1);
        Iterator<Integer> testI4 =test1.iterator();
        assertEquals(0, testI4.next());
        assertEquals(1, testI4.next());
        assertEquals(2, testI4.next());

        //contains counter:
        //0 : 2
        //1 : 2
        //2 : 0
        test1.contains(1);
        Iterator<Integer> testI5 =test1.iterator();
        assertEquals(0, testI5.next());
        assertEquals(1, testI5.next());
        assertEquals(2, testI5.next());

        //contains counter:
        //0 : 2
        //1 : 3
        //2 : 0
        test1.contains(1);
        assertEquals(1, test1.iterator().next());
    }
}
