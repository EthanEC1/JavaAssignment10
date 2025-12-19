// Ethan Coltrin
// CS 1450 T/R
// 12/01/2025
// Assignment 10
// This program populates a binary search tree with nodes that
//represent parrots based on data from text files

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ColtrinEthanAssignment10 {

	public static void main(String[] args) throws FileNotFoundException {
		//BST class instance
		BinaryTree binaryTree = new BinaryTree();
		
		//File reference variable 
		File parrotsFile = new File("parrots.txt");
		
		//Open file to read with scanner
		Scanner parrotsReader = new Scanner(parrotsFile);
		
		//Iterate through parrots file
		while(parrotsReader.hasNextLine()) {
			String line = parrotsReader.nextLine().trim();
			if(line.isEmpty()) continue;
			
			Scanner lineScan = new Scanner(line);
			
			//id, name, and phrase
			int id = lineScan.nextInt();
			String name = lineScan.next();
			String phrase = lineScan.hasNext() ? lineScan.nextLine().trim() : "";
			
			//parrot object representing parrots in file
			Parrot parrot = new Parrot(id, name, phrase);
			
			binaryTree.insert(parrot);
			lineScan.close();
		}
		parrotsReader.close();
		binaryTree.levelOrder();
		System.out.println();
		binaryTree.visitLeaves();
		
	}
}



class Parrot implements Comparable<Parrot>{
	private int id;
	private String name;
	private String songPhrase;
	
	public Parrot(int id, String name, String songPhrase) {
		this.id = id;
		this.name = name;
		this.songPhrase = songPhrase;
	}
	
	public String getName() {
		return name;
	}
	
	public String getSongPhrase() {
		return songPhrase;
	}
	
	public int getId() {
		return id;
	}
	
	@Override
	public int compareTo(Parrot otherParrot) {
		if (this.id < otherParrot.id) {
			return -1;
		}
		
		if(this.id > otherParrot.id) {
			return 1;
		}
		
		else {
			return 0;
		}
	}
}

class BinaryTree{
	private TreeNode root;
	
	public BinaryTree() {
		this.root = null;
	}
	
	public boolean insert(Parrot parrotToAdd) {
		
		
		if(root == null) {
			root = new TreeNode(parrotToAdd);
			return true;
		}
		
		TreeNode current = root;
		TreeNode parent = current;
		
		while(current != null) {
			parent = current;
			if(parrotToAdd.compareTo(current.parrot) < 0) {
				parent = current;
				current = current.left;		
			}
			else if(parrotToAdd.compareTo(current.parrot) > 0) {
				parent = current;
				current = current.right;
			}
			else {
				return false;
			}
		}
		TreeNode newNode = new TreeNode(parrotToAdd);
		if(parrotToAdd.compareTo(parent.parrot) < 0) {
			parent.left = newNode;
		}
		else {
			parent.right = newNode;
		}
		
		return true;
	}
	
	public void levelOrder() {
		if(root != null) {
			Queue<TreeNode> aQueue = new LinkedList<>();
			aQueue.offer(root);
			System.out.println("Parrot Christmas song");
			System.out.println("---------------------");
			
			while(!aQueue.isEmpty()) {
				TreeNode tempNode = aQueue.remove();
				System.out.print(tempNode.parrot.getSongPhrase() + " ");
				
				if(tempNode.left != null) {
					aQueue.offer(tempNode.left);
				}
				
				if(tempNode.right != null) {
					aQueue.offer(tempNode.right);
				}
			}
			System.out.println();
		}
	}
	
	public void visitLeaves() {
		System.out.println("Parrots on Leaf nodes");
		System.out.println("---------------------");
		visitLeaves(root);
	}
	
	private void visitLeaves(TreeNode aNode) {
		if(aNode == null) {
			return;
		}
		
		visitLeaves(aNode.left);
		visitLeaves(aNode.right);
		
		if(aNode.left == null && aNode.right == null) {
			System.out.println(aNode.parrot.getName());
		}
	}
	
	private class TreeNode{
		private Parrot parrot;
		private TreeNode left;
		private TreeNode right;
		
		public TreeNode(Parrot parrot) {
			this.parrot = parrot;
			this.left = null;
			this.right = null;
		}
	}
}
