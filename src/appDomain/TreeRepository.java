package appDomain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import implementations.BSTree;

/**
 * Loads and saves the whole tree in repository.ser.
 */
public class TreeRepository {

	public static final String FILE_NAME = "repository.ser";

	/**
	 * Reads the saved tree. Returns an empty tree when the file does not exist yet.
	 *
	 * @return the saved tree, or a new empty tree
	 * @throws IOException if the file exists but cannot be read
	 * @throws ClassNotFoundException if the saved data is not a BSTree
	 */
	public static BSTree load() throws IOException, ClassNotFoundException {
		File file = new File(FILE_NAME);
		if (!file.exists()) {
			return new BSTree();
		}

		try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
			Object saved = input.readObject();
			if (!(saved instanceof BSTree)) {
				throw new IOException("repository.ser does not contain a BSTree.");
			}
			return (BSTree) saved;
		}
	}

	/**
	 * Writes the whole tree, including each node's fileOccurrences, into repository.ser.
	 *
	 * @param tree the tree to save
	 * @throws IOException if the file cannot be written
	 * @throws NullPointerException if {@code tree} is {@code null}
	 */
	public static void save(BSTree tree) throws IOException {
		if (tree == null) {
			throw new NullPointerException("The tree to save cannot be null.");
		}

		try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
			output.writeObject(tree);
		}
	}
}