package de.uni_bremen.pi2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * hier implementiere ich ein Array, das sich selbst vergrössert, wenn es voll wird.
 * Man kann jede Typ reinstecken, weil es generisch mit E ist.
 *
 * @param <E> Der Typ der gespeicherte Elemente
 */
public class Array<E> implements Iterable<E> {

    /**
     * Ich speichere hier die Daten in einem internen Puffer.
     */

    @SuppressWarnings("unchecked")
    private E[] buffer;
    private int size;

    /**
     * Ich lege einen neuen Puffer mit der gegebenen Anfangskapazität an.
     * Die Größe des Arrays ist am Anfang 0, weil ich noch nichts geschrieben habe.
     *
     * @param initialCapacity die Startkapazitat des Puffers
     * @throws IllegalArgumentException wenn die initialCapacity negativ ist
     */
    public Array(final int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException(
                    "Kapazität darf nicht negativ sein: " + initialCapacity);
        }
        buffer = (E[]) new Object[initialCapacity];
        size = 0;
    }

    /**
     * Gibt zurück wie viele Elemente gespeichert sind.
     *
     * @return aktuelle Größe
     */
    public int size() {
        return size;
    }

    /**
     * Gibt die aktuelle Kapazitaet des Puffers zurück.
     *
     * @return aktuelle Kapazität
     */
    public int capacity() {
        return buffer.length;
    }

    /**
     * Ich schreibe einen Wert an die angegebene Stelle.
     * Falls der Index außerhalb der Kapazität liegt, vergrößere ich den Puffer
     * @param index die Stelle, an die ich schreiben möchte
     * @param value der Wert, den ich speichern möchte
     * @throws ArrayIndexOutOfBoundsException wenn der Index negativ ist
     */
    public void set(final int index, final E value) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        if (index >= buffer.length) {
            int newCapacity = buffer.length == 0 ? 1 : buffer.length;
            while (newCapacity <= index) {
                newCapacity *= 2;
            }
            final E[] newBuffer = (E[]) new Object[newCapacity];
            for (int i = 0; i < buffer.length; i++) {
                newBuffer[i] = buffer[i];
            }
            buffer = newBuffer;
        }
        buffer[index] = value;

        if (index + 1 > size) {
            size = index + 1;
        }
    }

    /**
     * Ich lese den Wert an der angegebenen Stelle aus.
     * Das geht nur innerhalb der aktuellen Größe (0 bis size-1).
     * @param index die Stelle, die ich lesen möchte
     * @return das Element an dieser Stelle, oder null wenn ich dort nie etwas geschrieben habe
     * @throws ArrayIndexOutOfBoundsException wenn der Index außerhalb der Grenzen liegt
     */
    public E get(final int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return buffer[index];
    }

    /**
     * Ich gebe einen Iterator zurück, damit man mit for-each über das Array iterieren kann.
     * Der Iterator geht von Index 0 bis size-1 durch.
     * @return Iterator über alle gesetzten Elemente
     */
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int current = 0;

            /**
             * Ich prüfe, ob es noch weitere Elemente gibt.
             * @return true solange ich noch nicht am Ende bin
             */
            public boolean hasNext() {
                return current < size;
            }

            /**
             * Ich gebe das nächste Element zurück und gehe einen Schritt weiter.
             * @return das nächste Element
             * @throws NoSuchElementException wenn es kein nächstes Element mehr gibt
             */
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return buffer[current++];
            }
        };
    }
}