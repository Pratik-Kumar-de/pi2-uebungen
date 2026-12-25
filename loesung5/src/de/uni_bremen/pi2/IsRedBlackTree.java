package de.uni_bremen.pi2;

import static de.uni_bremen.pi2.Node.*; // LEFT, RIGHT
import static de.uni_bremen.pi2.RBNode.Color.*; // RED, BLACK
import static de.uni_bremen.pi2.IsRedBlackTree.Result.*; // OK ...

/** Klasse zum Überprüfen der Eigenschaften von Rot-Schwarz-Bäumen. */
public class IsRedBlackTree {
    /**
     * Das Ergebnis eines Tests.
     */
    public enum Result {
        /**
         * Prüfung erfolgreich.
         */
        OK,
        /**
         * Ein Knoten hat color = null, also weder rot noch schwarz.
         */
        COLOR_IS_NULL,

        /**
         * Die Wurzel ist rot, sollte aber schwarz sein.
         */
        ROOT_IS_RED,

        /**
         * Ein roter Knoten hat mindestens ein rotes Kind.
         */
        RED_NODE_HAS_RED_CHILD,

        /**
         * Es gibt zwei Pfade zu Blättern mit unterschiedlicher Schwarzhöhe.
         */
        DIFFERENT_BLACK_HEIGHTS

        // Die fünfte Eigenschaft (Blätter sind schwarz) kann nicht verletzt
        // werden, weil Blätter null-Referenzen sind. deshalb gibt es dafür hier
        // keine eigene Konstante.
    }

    /**
     * Die Methode überprüft die Rot-Schwarz-Eigenschaften.
     *
     * @param tree Der Baum, dessen Eigenschaften geprüft werden.
     * @param <E>  Der Typ der im Baum gespeicherten Werte.
     * @return Das Ergebnis der Prüfung.
     */
    public static <E extends Comparable<E>> Result check(final RBTree<E> tree) {
        final RBNode<E> root = (RBNode<E>) tree.root;

        // Eigenschaft 5: Wurzel muss schwarz sein (falls Baum nicht leer ist).
        if (root != null && root.color == RED) {
            return ROOT_IS_RED;
        }

        // Rest des Baums rekursiv prüfen, dabei wird die Schwarzhöhe mitgezählt.
        return checkNode(root).result;
    }

    /**
     * Prüft einen Teilbaum rekursiv auf die Eigenschaften 1, 3 und 4 und
     * berechnet dabei gleich die Schwarzhöhe des Teilbaums mit.
     *
     * @param node Wurzel des Teilbaums, null falls Blatt.
     * @param <E>  Der Typ der im Baum gespeicherten Werte.
     * @return Prüfergebnis zusammen mit der Schwarzhöhe des Teilbaums.
     */
    private static <E> Check checkNode(final Node<E> node) {
        // Ein Blatt (null) ist schwarz und hat Schwarzhöhe 0.
        if (node == null) {
            return new Check(OK, 0);
        }

        // Typumwandlung nötig, um an color zu kommen.
        final RBNode<E> current = (RBNode<E>) node;

        // Eigenschaft 1: Knoten muss rot oder schwarz sein.
        if (current.color == null) {
            return new Check(COLOR_IS_NULL, 0);
        }

        final Check left = checkNode(current.children[LEFT]);
        if (left.result != OK) {
            return left;
        }
        final Check right = checkNode(current.children[RIGHT]);
        if (right.result != OK) {
            return right;
        }

        // Eigenschaft 3: roter Knoten darf keine roten Kinder haben.
        if (current.color == RED) {
            final RBNode<E> leftChild = (RBNode<E>) current.children[LEFT];
            final RBNode<E> rightChild = (RBNode<E>) current.children[RIGHT];
            if (leftChild != null && leftChild.color == RED
                    || rightChild != null && rightChild.color == RED) {
                return new Check(RED_NODE_HAS_RED_CHILD, 0);
            }
        }

        // Eigenschaft 4: beide Seiten müssen gleiche Schwarzhöhe haben.
        if (left.blackHeight != right.blackHeight) {
            return new Check(DIFFERENT_BLACK_HEIGHTS, 0);
        }

        // Schwarzer Knoten zählt eine Ebene mehr, roter nicht.
        final int blackHeight = left.blackHeight + (current.color == RED ? 0 : 1);
        return new Check(OK, blackHeight);
    }

    /**
     * Bündelt Prüfergebnis und Schwarzhöhe eines Teilbaums (für checkNode).
     */
    private static class Check {
        /**
         * Ergebnis der Prüfung des Teilbaums.
         */
        final Result result;

        /**
         * Schwarzhöhe des Teilbaums.
         */
        final int blackHeight;

        /**
         * Erzeugt ein neues Check-Objekt.
         *
         * @param result      Ergebnis der Prüfung des Teilbaums.
         * @param blackHeight Schwarzhöhe des Teilbaums.
         */
        Check(final Result result, final int blackHeight) {
            this.result = result;
            this.blackHeight = blackHeight;
        }
    }
}