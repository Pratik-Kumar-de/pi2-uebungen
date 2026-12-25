package de.uni_bremen.pi2;

/**
 * Alternative Implementierung zweier Sortierverfahren.
 */
public class Sort {
    /**
     * Sortieren durch Einfügen entsprechend der natürlichen Ordnung der
     * Elemente eines Arrays.
     * Das Suchen nach der Einfügestelle hat hier nur den Aufwand O(log N).
     * Das Verschieben hat aber weiterhin den Aufwand O(N).
     *
     * @param a   Das Array, das sortiert wird.
     * @param <T> Der Typ der Elemente des Arrays.
     */
    public static <T extends Comparable<T>> void insertionSort(final T[] a) {
        for (int i = 1; i < a.length; ++i) {
            final T element = a[i];
            final int p = findInsertionPoint(a, i, element);
            // a[p .. i-1] um eine Position nach rechts schieben (schnell, O(N)).
            System.arraycopy(a, p, a, p + 1, i - p);
            a[p] = element;
        }
    }

    /**
     * Bestimmt mittels binärer Suche die Einfügestelle für {@code element} im
     * bereits sortierten Bereich {@code a[0 .. to-1]}. Damit das Verfahren
     * stabil bleibt, wird die Stelle hinter allen gleich großen Elementen
     * geliefert (obere Schranke).
     *
     * @param a       Das Array, dessen vorderer Teil sortiert ist.
     * @param to      Erstes nicht sortiertes Element (Bereich ist a[0 .. to-1]).
     * @param element Das einzufügende Element.
     * @param <T>     Der Typ der Elemente des Arrays.
     * @return Index in [0, to], an dem element eingefügt werden muss.
     */
    private static <T extends Comparable<T>> int findInsertionPoint(final T[] a,
                                                                    final int to,
                                                                    final T element) {
        int low = 0;
        int high = to;
        while (low < high) {
            final int mid = (low + high) >>> 1;
            if (element.compareTo(a[mid]) < 0) {
                high = mid;          // element gehört vor a[mid]
            } else {
                low = mid + 1;       // element >= a[mid]: nach rechts (stabil)
            }
        }
        return low;
    }

    /**
     * QuickSort entsprechend der natürlichen Ordnung der Elemente eines
     * Arrays.
     *
     * @param a   Das Array, das sortiert wird.
     * @param <T> Der Typ der Elemente des Arrays.
     */
    public static <T extends Comparable<T>> void quickSort(final T[] a) {
        quickSort(a, 0, a.length - 1);
    }

    /**
     * Sortiert den Bereich a[bottom .. top] mit QuickSort. Das Pivot-Element
     * nimmt ganz normal an der Aufteilung teil (ab bottom). In den inneren
     * Schleifen wird auf die Index-Bereichsprüfung verzichtet.
     *
     * @param a      Das zu sortierende Array.
     * @param bottom Untere Grenze des Bereichs (inklusive).
     * @param top    Obere Grenze des Bereichs (inklusive).
     * @param <T>    Der Typ der Elemente des Arrays.
     */
    private static <T extends Comparable<T>> void quickSort(final T[] a,
                                                            final int bottom,
                                                            final int top) {
        if (bottom < top) {
            final T pivot = selectPivot(a, bottom, top);
            if (pivot != null) {                 // null => Bereich ist bereits sortiert
                int i = bottom;
                int j = top;
                do {
                    // Pivot-Wert ist im Bereich vorhanden -> Wächter nach rechts.
                    while (a[i].compareTo(pivot) < 0) {
                        ++i;
                    }
                    // Es existiert ein Element < pivot -> Wächter nach links.
                    while (a[j].compareTo(pivot) >= 0) {
                        --j;
                    }
                    if (i < j) {
                        swap(a, i, j);
                    }
                } while (i < j);
                quickSort(a, bottom, j);
                quickSort(a, j + 1, top);
            }
        }
    }

    /**
     * Wählt ein Pivot-Element, das garantiert nicht das kleinste im Bereich
     * a[bottom .. top] ist. Es wird vom ersten Element ausgehend gesucht, bis
     * sich ein Element vom ersten unterscheidet; zurückgeliefert wird das
     * größere der beiden. Sind alle Elemente gleich, wird null geliefert.
     *
     * @param a      Das Array.
     * @param bottom Untere Grenze des Bereichs (inklusive).
     * @param top    Obere Grenze des Bereichs (inklusive).
     * @param <T>    Der Typ der Elemente des Arrays.
     * @return Das Pivot-Element oder null, falls alle Elemente gleich sind.
     */
    private static <T extends Comparable<T>> T selectPivot(final T[] a,
                                                           final int bottom,
                                                           final int top) {
        final T first = a[bottom];
        for (int i = bottom + 1; i <= top; ++i) {
            final int c = a[i].compareTo(first);
            if (c != 0) {
                return c > 0 ? a[i] : first;
            }
        }
        return null;
    }

    /**
     * Tauscht zwei Elemente eines Arrays aus.
     *
     * @param a Das Array, in dem die beiden Elemente getauscht werden.
     * @param i Der Index des einen Elements.
     * @param j Der Index des anderen Elements.
     */
    private static void swap(final Object[] a, final int i, final int j) {
        final Object temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}