package de.uni_bremen.pi2;

/**
 * Implementierung der Frequency-Count-Regel (FC-Regel) für eine Menge.
 * Jedes Mal wenn ein Element gefunden wird, wird sein Zugriffszähler
 * Elemente mit höherer Zugriffszahl stehen weiter vorne in der Liste.
 * Ich erbe direkt von Set, weil ich eine eigene Einfügestrategie benotige.
 *
 * @param <E> Der Typ der Elemente. Dieser muss equals sinnvoll implementieren.
 */
public class SetFC<E> extends Set<E>
{
    /**
     * Fügt ein neues Element in die Liste ein.
     *Ein neues Element hat Frequency 0, kommt also ans Ende.
     *
     * @param element Das Element, das eingefügt werden soll.
     */
    @Override
    void addToList(final E element)
    {
        insertSorted(new Node<>(element, null));
    }

    /**
     * Prüft, ob ein bestimmtes Element in der Menge enthalten ist.
     * Wenn es gefunden wird, wird seine Zugriffshaeufigkeit um 1 erhoehen,
     * der Knoten wird ausgehängt und mit insertSorted an die korrekte
     * Position einsortiert. Die Liste wird für die Suche nur einmal
     * durchlaufen.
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

        while (current != null)
        {
            if (current.getElement().equals(element))
            {
                current.incFrequency();

                if (prev != null)
                {
                    prev.setNext(current.getNext());
                }
                else
                {
                    setHead(current.getNext());
                }
                current.setNext(null);
                insertSorted(current);
                return true;
            }
            prev = current;
            current = current.getNext();
        }
        return false;
    }

    /**
     * Sortiert einen Knoten anhand seiner Zugriffshaeufigkeit in die Liste ein.
     * Die Liste ist nach absteigender Frequency geordnet. Ich suche die erste
     * Position, an der die Frequency des Knotens groesser oder gleich der
     * des naechsten Listenelements ist, und hänge ihn dort ein.
     *
     * @param node Der einzufuegende Knoten.
     */
    private void insertSorted(final Node<E> node)
    {
        Node<E> current = getHead();
        Node<E> prev = null;

        while (current != null && current.getFrequency() > node.getFrequency())
        {
            prev = current;
            current = current.getNext();
        }

        node.setNext(current);
        if (prev == null)
        {
            setHead(node);
        }
        else
        {
            prev.setNext(node);
        }
    }
}