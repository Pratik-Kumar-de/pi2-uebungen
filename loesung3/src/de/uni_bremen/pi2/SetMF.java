package de.uni_bremen.pi2;

/**
 * Implementierung der Move to front Regel (MF-Regel) für eine Menge.
 * Wie bei SetNaive kommen neue Elemente an den Anfang.
 * Wenn ich ein Element finde, verschiebe ich es an den Anfang.
 * Ich erbe von SetNaive damit ich addToList nicht nochmal schreiben muss.
 *
 * @param <E> Der Typ der Elemente. Dieser muss equals sinnvoll implementieren.
 */
public class SetMF<E> extends SetNaive<E>
{
    /**
     * Prüftft, ob ein bestimmtes Element in der Menge enthalten ist.
     * Ich verfolge beim Durchlaufen den Vorgaenger Knoten mit, damit ich
     * den gefundenen Knoten aushaengen und an den Anfang verschieben kann.
     * Die Liste wird dabei nur einmal durchlaufen.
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
                if (prev != null)
                {
                    prev.setNext(current.getNext());
                    current.setNext(getHead());
                    setHead(current);
                }
                return true;
            }
            prev = current;
            current = current.getNext();
        }
        return false;
    }
}