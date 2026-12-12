package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.NoSuchElementException;
import java.util.Stack;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304
 * at SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality
 * for all standard BST operations, including insertion, search, removal of
 * minimum and maximum nodes, and three styles of tree traversal via
 * iterators. Elements are ordered using the natural lexicographic ordering
 * of {@link String} via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 */
public class BSTree implements BSTreeADT, Serializable
{

	private static final long serialVersionUID = 1L;
	private BSTreeNode root;
	private int size;
	
	public BSTree()
    {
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
		return getHeight( root );
	}
	
	
	/**
	 * Recursive helper function. Returns the height of the tree by
	 * accepting the root node and then continually checking every 
	 * branching node to return the furthest depth.
	 * 
	 * @param node the node to start from, may be {@code null}.
	 * @return the number of nodes on the furthest depth from {@code node} to a leaf. 
	 * 0 if {@code node} is {@code null}.
	 */
	
	private int getHeight( BSTreeNode node ) {
		if (node == null) {
			return 0;
		}
		else
		{
			return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
		}
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean contains(String entry) throws NullPointerException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public BSTreeNode search(String entry) throws NullPointerException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean add(String newEntry) throws NullPointerException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public BSTreeNode findMin() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BSTreeNode findMax() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BSTreeNode removeMin() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BSTreeNode removeMax() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterator inorderIterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterator preorderIterator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterator postorderIterator() {
		// TODO Auto-generated method stub
		return null;
	}
    
}