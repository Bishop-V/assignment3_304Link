package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import implementations.BSTree;
import implementations.BSTreeNode;
import utilities.Iterator;

/**
 * Tracks error codes found in log files using a binary search tree.
 * Each error code is stored along with the filenames and line numbers
 * where the error occurred.
 * 
 * The error tree is loaded from a serialized file when an ErrorTracker
 * object is created and saved whenever a file is processed.
 */
public class ErrorTracker {
	
	private BSTree errorTree;

	/**
	 * Constructs an ErrorTracker object.
	 * Attempts to load an existing error tree from the repository.
	 * If loading fails, a new empty binary search tree is created.
	 */
	public ErrorTracker() {
		try {
			this.errorTree = TreeRepository.load();
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
			this.errorTree = new BSTree();
		}
	}
	
	/**
	 * Processes a log file and records each error code found.
	 * Each line is read, and the first word is treated as the error code.
	 * If the error code already exists in the tree, its occurrence is
	 * updated with the filename and line number. Otherwise, a new node
	 * is created and added to the tree.
	 * The updated tree is saved to the repository after processing.
	 *
	 * @param filename the name or path of the file to process
	 */
	public void processErrors(String filename) {
		File file = new File(filename);
		int lineNumber = 0;
		
		try (Scanner sc = new Scanner(file)) {

			while (sc.hasNextLine()) {
				lineNumber++;
				String line = sc.nextLine();
				String errorCode = line.split(" ")[0];
				
				BSTreeNode existingNode = errorTree.search(errorCode);
				if (existingNode != null) {
					existingNode.addOccurrence(filename, lineNumber);
				} else {
					BSTreeNode newNode = new BSTreeNode(errorCode);
					newNode.addOccurrence(filename, lineNumber);
					errorTree.addNode(newNode);
				}
				
			} 
			
			TreeRepository.save(errorTree);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Prints all error codes and their associated filenames 
	 * using an inorder traversal of the binary search tree.
	 */
	public void printInorder() {
		Iterator iterator = errorTree.inorderIterator();
		while (iterator.hasNext()) {
			String currError = iterator.next();
			BSTreeNode currNode = errorTree.search(currError);
			System.out.print(currError + " -> ");
			
			for (String filename : currNode.getFileNames()) {
				System.out.print("[" + filename + "] ");
			}
			System.out.println();
		}
	}
	
	/**
	 * Prints all error codes, their associated filenames, and
	 * the line numbers where they occurred using a preorder
	 * traversal of the binary search tree.
	 */
	public void printPreorder() {
		Iterator iterator = errorTree.preorderIterator();
		while (iterator.hasNext()) {
			String currError = iterator.next();
			BSTreeNode currNode = errorTree.search(currError);
			System.out.print(currError + " -> ");
			
			for (String filename : currNode.getFileNames()) {
				System.out.print("[" + filename + ": ");
				int[] lines = currNode.getLineNumbers(filename);
				for (int i = 0; i < lines.length; i++) {
					System.out.print(lines[i]);
					if (i < lines.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.print("] ");
			}
			System.out.println();
		}
	}

	/**
	 * Prints all error codes, their associated filenames, line numbers,
	 * and total occurrence frequencies using a postorder traversal
	 * of the binary search tree.
	 */
	public void printPostorder() {
		Iterator iterator = errorTree.postorderIterator();
		while (iterator.hasNext()) {
			String currError = iterator.next();
			BSTreeNode currNode = errorTree.search(currError);
			System.out.print(currError + " -> ");
			
			for (String filename : currNode.getFileNames()) {
				System.out.print("[" + filename + ": ");
				int[] lines = currNode.getLineNumbers(filename);
				for (int i = 0; i < lines.length; i++) {
					System.out.print(lines[i]);
					if (i < lines.length - 1) {
						System.out.print(", ");
					}
				}
				System.out.print("] ");
			}
			System.out.println(" (Frequency: " + currNode.getFrequency() + ")");
		}
	}
}
