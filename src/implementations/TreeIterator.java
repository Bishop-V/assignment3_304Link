package implementations;

import java.util.ArrayList;
import java.util.NoSuchElementException;

import utilities.Iterator;

public class TreeIterator implements Iterator {

	private final String[] elements;
	private int cursor;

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