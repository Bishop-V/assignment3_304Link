package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * A single node in a Binary Search Tree (BST), used as the building block for
 * BST implementations in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} element and maintains references to its
 * left and right child nodes. The left child holds a value that is
 * lexicographically less than this node's element, and the right child holds a
 * value that is lexicographically greater, consistent with BST ordering via
 * {@link String#compareTo(String)}.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTreeNode<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the node. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its usages.
 * </p>
 */
public class BSTreeNode implements Serializable {

	private static final long serialVersionUID = 1L;

	private String element;
	private BSTreeNode left, right;

	private LinkedHashMap<String, ArrayList<Integer>> fileOccurrences;

	/**
	 * Constructor for a new leaf node. Starts with no children.
	 * 
	 * @param element the {@link String} to hold in this node.
	 */
	public BSTreeNode(String element) {
		this.element = element;
		this.left = null;
		this.right = null;
		this.fileOccurrences = new LinkedHashMap<>();

	}

	/**
	 * Returns the element stored in this node.
	 *
	 * @return the String element stored in this node
	 */
	public String getElement() {
		return element;
	}

	/**
	 * Updates the element stored in this node.
	 *
	 * @param element the new String element to store
	 */
	public void setElement(String element) {
		this.element = element;
	}

	/**
	 * Returns the left child of this node.
	 *
	 * @return the left child node, or null if no left child exists
	 */
	public BSTreeNode getLeft() {
		return left;
	}

	/**
	 * Sets the left child of this node.
	 *
	 * @param left the node to assign as the left child
	 */
	public void setLeft(BSTreeNode left) {
		this.left = left;
	}

	/**
	 * Returns the right child of this node.
	 *
	 * @return the right child node, or null if no right child exists
	 */
	public BSTreeNode getRight() {
		return right;
	}

	/**
	 * Sets the right child of this node.
	 *
	 * @param right the node to assign as the right child
	 */
	public void setRight(BSTreeNode right) {
		this.right = right;
	}

	/**
	 * Records one time this error code appears in a log file.
	 *
	 * @param fileName the log file name
	 * @param lineNumber the line number in that file, starting at 1
	 * @throws NullPointerException if {@code fileName} is {@code null}
	 */
	public void addOccurrence(String fileName, int lineNumber) {
		if (fileName == null) {
			throw new NullPointerException("File name cannot be null.");
		}
		// This file name has no record yet, so get returns null.
		ArrayList<Integer> lines = fileOccurrences.get(fileName);
		if (lines == null) { 
			lines = new ArrayList<Integer>();
			fileOccurrences.put(fileName, lines);
		}
		lines.add(lineNumber);
	}

	/**
	 * Returns the log file names in the order they were first recorded.
	 *
	 * @return a new array of file names; empty when this code has not occurred
	 */
	public String[] getFileNames() {
		String[] names = new String[fileOccurrences.size()];
		int index = 0;
		for (String fileName : fileOccurrences.keySet()) {
			names[index] = fileName;
			index++;
		}
		return names;
	}

	/**
	 * Returns the line numbers for one log file, in the order they were recorded.
	 *
	 * @param fileName the log file name
	 * @return a new array of line numbers; empty when this file has no record
	 * @throws NullPointerException if {@code fileName} is {@code null}
	 */
	public int[] getLineNumbers(String fileName) {
		if (fileName == null) {
			throw new NullPointerException("File name cannot be null.");
		}

		ArrayList<Integer> lines = fileOccurrences.get(fileName);
		if (lines == null) {
			return new int[0];
		}

		int[] result = new int[lines.size()];
		for (int i = 0; i < lines.size(); i++) {
			result[i] = lines.get(i);
		}
		return result;
	}

	/**
	 * Returns how many times this error code has been recorded.
	 *
	 * @return the total number of line records across all files
	 */
	public int getFrequency() {
		int count = 0;
		for (ArrayList<Integer> lines : fileOccurrences.values()) {
			count = count + lines.size();
		}
		return count;
	}

}