package implementations;

import java.util.ArrayList;
import java.util.NoSuchElementException;

import utilities.Iterator;

/**
 * An iterator that traverses through a collection of strings
 * stored in an array.
 * 
 * The iterator creates an array copy of the provided ArrayList
 * and uses a cursor to keep track of the current position.
 */
public class TreeIterator implements Iterator {

	private final String[] elements;
	private int cursor;

	/**
	 * Constructs a TreeIterator using the elements from the
	 * provided ArrayList.
	 * Copies the elements into an array and initializes the
	 * cursor to the beginning of the collection.
	 *
	 * @param source the ArrayList containing the elements to iterate over
	 */
	TreeIterator(ArrayList<String> source) {
		this.elements = new String[source.size()];
		for (int i = 0; i < source.size(); i++) {
			this.elements[i] = source.get(i);
		}
		this.cursor = 0;
	}

	@Override
	public boolean hasNext() {
		return cursor < elements.length;
	}

	@Override
	public String next() throws NoSuchElementException {
		if (!hasNext()) {
			throw new NoSuchElementException("The iterator has no more elements.");
		}
		String value = elements[cursor];
		cursor++;
		return value;
	}
}