package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304 at
 * SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality for
 * all standard BST operations, including insertion, search, removal of minimum
 * and maximum nodes, and three styles of tree traversal via iterators. Elements
 * are ordered using the natural lexicographic ordering of {@link String} via
 * {@link String#compareTo(String)}.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 */
public class BSTree implements BSTreeADT, Serializable {

	private static final long serialVersionUID = 1L;
	private BSTreeNode root;
	private int size;

	/**
	 * Constructs an empty binary search tree.
	 * Initializes the root to null and the tree size to zero.
	 */
	public BSTree() {
		this.root = null;
		this.size = 0;
	}

	@Override
	public BSTreeNode getRoot() throws NullPointerException {

		if (root == null) {
			throw new NullPointerException("The tree is empty, no root exists.");
		}

		return root;
	}

	@Override
	public int getHeight() {
		return getHeight(root);
	}

	/**
	 * Recursive helper function. Returns the height of the tree by accepting the
	 * root node and then continually checking every branching node to return the
	 * furthest depth.
	 *
	 * @param node the node to start from, may be {@code null}.
	 * @return the number of nodes on the furthest depth from {@code node} to a
	 *         leaf. 0 if {@code node} is {@code null}.
	 */

	private int getHeight(BSTreeNode node) {
		if (node == null) {
			return 0;
		} else {
			return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
		}
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public void clear() {
		root = null;
		size = 0;
	}

	@Override
	public boolean contains(String entry) throws NullPointerException {
		// NullPointerException is handled by search
		return search(entry) != null;
	}

	@Override
	public BSTreeNode search(String entry) throws NullPointerException {
		if (entry == null) {
			throw new NullPointerException("Search entry cannot be null.");
		}
		return search(root, entry);
	}

	/**
	 * Recursive helper function. Returns the {@code node} with the given entry by
	 * accepting the root node. It then compares the entry at every node to decide
	 * whether to continue to search the left side or right side, until the entry is
	 * found or there are no more nodes left to check.
	 *
	 * @param node  the node to start from, may be {@code null}.
	 * @param entry the element to search for.
	 * @return the node holding {@code entry}. {@code null} if {@code entry} is not
	 *         found in the tree.
	 */

	private BSTreeNode search(BSTreeNode node, String entry) {
		if (node == null) {
			return null;
		}

		int compare = entry.compareTo(node.getElement());

		if (compare < 0) {
			return search(node.getLeft(), entry);
		}

		else if (compare > 0) {
			return search(node.getRight(), entry);
		}

		return node;
	}

	@Override
	public boolean add(String newEntry) throws NullPointerException {
		if (newEntry == null) {
			throw new NullPointerException("Entry cannot be null.");
		}

		// Initialize as tree root if empty.
		if (root == null) {
			root = new BSTreeNode(newEntry);
			size++;
			return true;
		}

		return add(root, newEntry);
	}

	/**
	 * Recursive helper function. Takes the node root and a new entry. Compares the
	 * given entry at every node to decide whether to continue searching down the
	 * left or right side. When an empty spot is found, the entry is added there.
	 *
	 * @param node     the node to start from, cannot be {@code null}.
	 * @param newEntry the element to add.
	 * @return {@code true} if the entry was added. {@code false} if the entry is
	 *         already within the tree.
	 */
	private boolean add(BSTreeNode node, String newEntry) {
		int compare = newEntry.compareTo(node.getElement());

		if (compare < 0) {

			if (node.getLeft() == null) {
				node.setLeft(new BSTreeNode(newEntry));
				size++;
				return true;
			}

			return add(node.getLeft(), newEntry);

		} else if (compare > 0) {

			if (node.getRight() == null) {
				node.setRight(new BSTreeNode(newEntry));
				size++;
				return true;
			}

			return add(node.getRight(), newEntry);
		}

		return false; // Duplicate
	}
	
	/**
	 * Inserts an existing BSTreeNode into the binary search tree
	 * using its element to determine its appropriate position.
	 * Duplicate elements are not added. A separate method for adding
	 * a node rather than a string is required to avoid ambiguity
	 * when adding a null element.
	 *
	 * @param newNode the BSTreeNode to insert
	 * @return true if the node was successfully added; false if a
	 *         node containing the same element already exists
	 * @throws NullPointerException if {@code newNode} is null
	 */
	public boolean addNode(BSTreeNode newNode) throws NullPointerException {
		if (newNode == null) {
			throw new NullPointerException("Node cannot be null.");
		}

		// Initialize as tree root if empty.
		if (root == null) {
			root = newNode;
			size++;
			return true;
		}

		return addNode(root, newNode);
	}
	
	/**
	 * Recursively finds the appropriate position for a new node
	 * while maintaining BST ordering.
	 *
	 * @param currentNode the node currently being examined; cannot be null
	 * @param newNode the node to insert
	 * @return true if the node was added; false if an element with
	 *         the same value already exists
	 */
	private boolean addNode(BSTreeNode currentNode, BSTreeNode newNode) {
		int compare = newNode.getElement().compareTo(currentNode.getElement());

		if (compare < 0) {

			if (currentNode.getLeft() == null) {
				currentNode.setLeft(newNode);
				size++;
				return true;
			}

			return addNode(currentNode.getLeft(), newNode);

		} else if (compare > 0) {

			if (currentNode.getRight() == null) {
				currentNode.setRight(newNode);
				size++;
				return true;
			}

			return addNode(currentNode.getRight(), newNode);
		}

		return false; // Duplicate
	}

	@Override
	public BSTreeNode findMin() {

		if (root == null) {
			return null;
		}

		BSTreeNode currentNode = root;

		while (currentNode.getLeft() != null) {
			currentNode = currentNode.getLeft();
		}

		return currentNode;
	}

	@Override
	public BSTreeNode findMax() {
		if (root == null) {
			return null;
		}

		BSTreeNode currentNode = root;

		while (currentNode.getRight() != null) {
			currentNode = currentNode.getRight();
		}

		return currentNode;
	}

	@Override
	public BSTreeNode removeMin() {
		if (root == null) {
			return null;
		}

		BSTreeNode parent = null;
		BSTreeNode current = root;

		while (current.getLeft() != null) {
			parent = current;
			current = current.getLeft();
		}

		if (parent == null) // In case root is minimum
		{
			root = current.getRight();
		} else // remove minimum, move right subtree to left.
		{
			parent.setLeft(current.getRight());
		}

		size--;
		return current;
	}

	@Override
	public BSTreeNode removeMax() {
		if (root == null) {
			return null;
		}

		BSTreeNode parent = null;
		BSTreeNode current = root;

		while (current.getRight() != null) {
			parent = current;
			current = current.getRight();
		}

		if (parent == null) // In case root is maximum
		{
			root = current.getLeft();
		} else // remove maximum, move left subtree to right.
		{
			parent.setRight(current.getLeft());
		}

		size--;
		return current;
	}

	@Override
	public Iterator inorderIterator() {
		ArrayList<String> elements=new ArrayList<String>();
		collectInorder(root,elements);
		return new TreeIterator(elements);
		
	}

	/**
	 * Recursively collects elements in left, root, right order
	 * and adds them to the provided list.
	 *
	 * @param node the root of the subtree to traverse; may be null
	 * @param elements the list used to store the collected elements
	 */
	private void collectInorder(BSTreeNode node, ArrayList<String> elements) {
		if(node==null) {
			return;
		}
		collectInorder(node.getLeft(),elements);
		elements.add(node.getElement());
		collectInorder(node.getRight(),elements);
	}

	@Override
	public Iterator preorderIterator() {
		ArrayList<String> elements=new ArrayList<String>();
		collectPreorder(root,elements);
		return new TreeIterator(elements);
	}

	/**
	 * Recursively collects elements in root, left, right order
	 * and adds them to the provided list.
	 *
	 * @param node the root of the subtree to traverse; may be null
	 * @param elements the list used to store the collected elements
	 */
	private void collectPreorder(BSTreeNode node, ArrayList<String> elements) {
		if(node==null) {
			return;
		}
		elements.add(node.getElement());
		collectPreorder(node.getLeft(),elements);
		collectPreorder(node.getRight(),elements);
	}

	@Override
	public Iterator postorderIterator() {
		ArrayList<String> elements=new ArrayList<String>();
		collectPostorder(root,elements);
		return new TreeIterator(elements);
	}
	
	/**
	 * Recursively collects elements in left, right, root order
	 * and adds them to the provided list.
	 *
	 * @param node the root of the subtree to traverse; may be null
	 * @param elements the list used to store the collected elements
	 */
	private void collectPostorder(BSTreeNode node, ArrayList<String> elements) {
		if(node==null) {
			return;
		}
		collectPostorder(node.getLeft(),elements);
		collectPostorder(node.getRight(),elements);
		elements.add(node.getElement());
	}

}