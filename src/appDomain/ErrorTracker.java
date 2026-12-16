package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import implementations.BSTree;
import implementations.BSTreeNode;
import utilities.Iterator;

public class ErrorTracker {
	
	private BSTree errorTree;

	public ErrorTracker() {
		try {
			this.errorTree = TreeRepository.load();
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
			this.errorTree = new BSTree();
		}
	}
	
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
