/*
 * Giovanni Quintero
 * CS1150 (M/W)
 * Due: Wed Nov 12, 2025
 * Assignment 10
 *
 * Task #1: Place the Tree objects into an array and perform various manipulations on the array within main.
 * Task #2: Create one Forest object, place the Tree objects into the Forest, and perform similar 
 *  manipulations on the array that is now inside the Forest object
*/
public class QuinteroGiovanniAssignment10 {

	public static void main(String[] args) {
		
		Tree[] trees = new Tree[7];// create array of trees and allocate memory
		
		// add 7 different trees and height to tree array
		trees[0] = new Tree("Giant Sequoia", 275);
		trees[1] = new Tree("Fremont Cottonwood", 68 );
		trees[2] = new Tree("Sitka Spruce", 330);
		trees[3] = new Tree("Coast Douglas Fir", 297);
		trees[4] = new Tree("Costal Redwood", 379);
		trees[5] = new Tree("Southern Magnolia", 87);
		trees[6] = new Tree("White Oak", 144);
	
		//print out all trees in array
		System.out.println("********************************************");
		System.out.println("\t    Trees In Array");
		System.out.println("********************************************\n");
		System.out.println("--------------------------------------------");
		System.out.println("Tree\t\t\tHeight");
		System.out.println("--------------------------------------------");
		
		for(int i = 0; i < trees.length; i++) {
			System.out.printf("%-20s\t%d\n", trees[i].getType(), trees[i].getHeight());
		}
		//print out tallest tree in the array
		System.out.println("--------------------------------------------");
		System.out.println("Tallest tree in the array of trees");
		System.out.println("--------------------------------------------");
		
		int tallestTree = 0;// test value to find largest tree
		//loop to find the tallest tree
		for(int i = 0; i < trees.length; i++) {
			if(trees[i].getHeight() > trees[tallestTree].getHeight()) {
				tallestTree = i;
			}
		}
		
		System.out.println("Tree: " + trees[tallestTree].getType());
		System.out.println("Height: " + trees[tallestTree].getHeight() + " feet");
		
		
		// New forest variable
		Forest theForest = new Forest("Redwood National Forest", 200);
		
		//add all trees from trees array to the forest 
		for(int i = 0; i < trees.length; i++) {
			theForest.addTree(trees[i]);
		}
		//print trees inside the forest
		System.out.println("\n********************************************");
		System.out.println("\t    Trees In Forest");
		System.out.println("********************************************\n");
		theForest.displayTrees();
		
		//print tallest tree inside the forest 
		System.out.println("--------------------------------------------");
		System.out.println("Tallest tree in the forest");
		System.out.println("--------------------------------------------");
	
		Tree tallestTreeInForest = theForest.findTallestTree();// new tree that is the tallest in the forest 
		
		System.out.println("Forest: " + theForest.getName());
		System.out.println("Tree: " + tallestTreeInForest.getType());
		System.out.println("Height: " + tallestTreeInForest.getHeight() + " feet");
		

	}//main

}//Assignment10

class Tree{
	private String type; // string for type of tree
	private int height; // integer for the tree's height
	
	public Tree(String type, int height) {
		this.type = type;
		this.height = height;
	}
	
	public String getType() {
		return type;
	}
	
	public int getHeight() {
		return height;
	}
}//Tree

class Forest{
	private String name; // name of the forest
	private Tree[] trees; // the trees inside the forest
	private int currentNumTrees; // the amount of trees in the forest 
	
	public Forest(String name, int maxNumTrees) {
		this.name = name;
		trees = new Tree[maxNumTrees];// max possible amount of trees in this forest 
		currentNumTrees = 0; // new forest will always be empty till specifically filled 
		
	}
	
	public String getName() {
		return name;
	}
	
	public void addTree(Tree addtoTree) {
		//adds tree to the forest and +1 to the current amount of trees 
		if (currentNumTrees < trees.length) {
			trees[currentNumTrees] = addtoTree;
			currentNumTrees++;
		}
	}
	
	public Tree findTallestTree() {
		int tallestTree = 0;// test value to find largest tree
		
		//loop to find the tallest tree
		for(int i = 0; i < currentNumTrees; i++) {
			if(trees[i].getHeight() > trees[tallestTree].getHeight()) {
				tallestTree = i;
			}
		}
		return trees[tallestTree];

	}
	public void displayTrees() {
		//display trees in the array
		System.out.println("--------------------------------------------");
		System.out.println("Tree\t\t\tHeight");
		System.out.println("--------------------------------------------");
		for(int i = 0; i < currentNumTrees; i++) {
			System.out.printf("%-20s\t%d\n", trees[i].getType(), trees[i].getHeight());

		}
	}
	
	
}//Forest



