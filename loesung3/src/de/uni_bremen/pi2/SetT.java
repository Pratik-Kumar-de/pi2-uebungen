package de.uni_bremen.pi2;

/**
 * Implementierung der Transpose-Regel (T-Regel) fürr eine Menge.
 * Wenn ein Element gefunden wird, wird es mit seinem Vorgänger Knoten
 * vertauscht, also eine Stelle näher zum Listenanfang verschoben.
 * Laut Aufgabe muessen die Knoten selbst vertauscht werden,
 * nicht die Inhalte der Knoten.
 * Ich erbe von SetNaive, um addToList nicht nochmal implementieren zu müssen.
 *
 * @param <E> Der Typ der Elemente. Dieser muss equals sinnvoll implementieren.
 */
public class SetT<E> extends SetNaive<E>
{
    /**
     * Prüft, ob ein bestimmtes Element in der Menge enthalten ist.
     * Ich verfolge beim Durchlaufen den Vorgaenger (prev) und den
     * Vorgaenger des Vorgaengers (prevPrev), um den Tausch der Knoten
     * korrekt durchfuehren zu koennen. Die Liste wird nur einmal durchlaufen.
     *
     * @param element Das gesuchte Element. Darf auch null sein,
     *                ist dann aber garantiert nicht enthalten.
     * @return true, wenn das Element gefunden wurde, sonst false.
     */
    @Override
    public boolean contains(final E element)
    {
        Node<E> current = getHead();
        Node<E> prev = null;
        Node<E> prevPrev = null;

        while (current != null)
        {
            if (current.getElement().equals(element))
            {
                if (prev != null)
                {
                    prev.setNext(current.getNext());
                    current.setNext(prev);

                    if (prevPrev == null)
                    {
                        setHead(current);
                    }
                    else
                    {
                        prevPrev.setNext(current);
                    }
                }
                return true;
            }
            prevPrev = prev;
            prev = current;
            current = current.getNext();
        }
        return false;
    }
}