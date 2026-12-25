package de.uni_bremen.pi2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import static de.uni_bremen.pi2.IsRedBlackTree.Result.*;
import static de.uni_bremen.pi2.RBNode.Color.*;

/** Test-Klasse für die Klasse {@link IsRedBlackTree}. */
public class IsRedBlackTreeTest
{
    // Testet hier, ob IsRedBlackTree.check richtig funktioniert
    // und dann damit, ob RBTree richtig funktioniert. toString-
    // Methoden brauchen nicht getestet zu werden.

    /**
     * Baut den Baum von Hand nach. Der ist
     * korrekt, also sollte check() hier OK liefern.
     * korrekt, also sollte check() hier OK liefern
     */
    @Test
    void validTreeFromSlidesIsOk()
    {
        final RBNode<Integer> n6 = new RBNode<>(6, RED, null, null);
        final RBNode<Integer> n1 = new RBNode<>(1, BLACK, null, n6);
        final RBNode<Integer> n11 = new RBNode<>(11, BLACK, null, null);
        final RBNode<Integer> n8 = new RBNode<>(8, RED, n1, n11);

        final RBNode<Integer> n15 = new RBNode<>(15, BLACK, null, null);
        final RBNode<Integer> n22 = new RBNode<>(22, RED, null, null);
        final RBNode<Integer> n27 = new RBNode<>(27, RED, null, null);
        final RBNode<Integer> n25 = new RBNode<>(25, BLACK, n22, n27);
        final RBNode<Integer> n17 = new RBNode<>(17, RED, n15, n25);

        final RBNode<Integer> root = new RBNode<>(13, BLACK, n8, n17);
        final RBTree<Integer> tree = new RBTree<>(root);

        assertEquals(OK, IsRedBlackTree.check(tree));
    }

    /** Ein leerer Baum hat keine Wurzel und erfüllt damit alle Eigenschaften. */
    @Test
    void emptyTreeIsOk()
    {
        final RBTree<Integer> tree = new RBTree<>();
        assertEquals(OK, IsRedBlackTree.check(tree));
    }

    /** Wurzel ist absichtlich rot statt schwarz. */
    @Test
    void redRootIsDetected()
    {
        final RBNode<Integer> root = new RBNode<>(5, RED, null, null);
        final RBTree<Integer> tree = new RBTree<>(root);

        assertEquals(ROOT_IS_RED, IsRedBlackTree.check(tree));
    }

    /** Zwei rote Knoten hintereinander, das darf nicht sein. */
    @Test
    void redChildOfRedNodeIsDetected()
    {
        final RBNode<Integer> child2 = new RBNode<>(3, RED, null, null);
        final RBNode<Integer> child1 = new RBNode<>(5, RED, child2, null);
        final RBNode<Integer> root = new RBNode<>(10, BLACK, child1, null);
        final RBTree<Integer> tree = new RBTree<>(root);

        assertEquals(RED_NODE_HAS_RED_CHILD, IsRedBlackTree.check(tree));
    }

    /** Linker und rechter Teilbaum haben absichtlich unterschiedliche Schwarzhöhe. */
    @Test
    void differentBlackHeightsAreDetected()
    {
        final RBNode<Integer> leftChild = new RBNode<>(5, BLACK, null, null);
        final RBNode<Integer> root = new RBNode<>(10, BLACK, leftChild, null);
        final RBTree<Integer> tree = new RBTree<>(root);

        assertEquals(DIFFERENT_BLACK_HEIGHTS, IsRedBlackTree.check(tree));
    }

    /** Farbe ist null, also weder rot noch schwarz (siehe Fußnote 3 im Blatt). */
    @Test
    void nullColorIsDetected()
    {
        final RBNode<Integer> root = new RBNode<>(5, null, null, null);
        final RBTree<Integer> tree = new RBTree<>(root);

        assertEquals(COLOR_IS_NULL, IsRedBlackTree.check(tree));
    }

    /**
     * Fügt viele Werte in einen RBTree ein und prüft nach jedem Einfügen,
     * ob der Baum noch ein gültiger Rot-Schwarz-Baum ist.
     */
    @Test
    void insertKeepsTreeValid()
    {
        final RBTree<Integer> tree = new RBTree<>();
        for (int i = 1; i <= 30; i++) {
            tree.insert(i);
            assertEquals(OK, IsRedBlackTree.check(tree));
        }
    }

    /** Eingefügte Werte müssen danach auch wiedergefunden werden. */
    @Test
    void insertedValuesCanBeFound()
    {
        final RBTree<Integer> tree = new RBTree<>();
        tree.insert(5);
        tree.insert(2);
        tree.insert(8);
        tree.insert(1);

        assertEquals(5, tree.search(5));
        assertEquals(2, tree.search(2));
        assertEquals(8, tree.search(8));
        assertEquals(1, tree.search(1));
        assertNull(tree.search(99));
    }

    /**
     * Löscht Werte wieder aus einem RBTree und prüft, ob der Baum danach
     * noch gültig ist und die gelöschten Werte nicht mehr gefunden werden.
     */
    @Test
    void deleteKeepsTreeValidAndRemovesValue()
    {
        final RBTree<Integer> tree = new RBTree<>();
        for (int i = 1; i <= 30; i++) {
            tree.insert(i);
        }

        tree.delete(10);
        tree.delete(1);
        tree.delete(30);

        assertEquals(OK, IsRedBlackTree.check(tree));
        assertNull(tree.search(10));
        assertNull(tree.search(1));
        assertNull(tree.search(30));
        assertEquals(15, tree.search(15));
    }
}
