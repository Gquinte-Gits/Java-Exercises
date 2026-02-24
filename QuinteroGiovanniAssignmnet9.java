/*
	 * Giovanni Quintero
	 * CS1150 (M/W)
	 * Due: Wed Nov 5, 2025
	 * Assignment 9
	 * Write a program that manipulates arrays by creating and filling arrays with different values, 
	 * identifying duplicate values, finding common values, and displaying the arrays.
	 */
import java.util.Arrays; 
public class QuinteroGiovanniAssignmnet9 {

	public static void main(String[] args) {

		int[] numbers1 = {4, 11, 5, 10, 7, 6, 8, 9};	// No duplicates
		int[] numbers2 = {5, 6, 3, 8, 8, 7, 4, 5}; 	// 5 & 8 duplicated twice
		int[] numbers3 = {3, 3, 4, 3, 6, 3};		// 3 is duplicated 4 times 

		// section for displaying original arrays
		System.out.println("*******************************");
		System.out.println("Original Arrays");
		System.out.println("*******************************");
		
		//display array 1 
		String array1 = "numbers1";
		display(numbers1, array1);
		//display array 2
		String array2 = "numbers2";
		display(numbers2, array2);
		//display array3
		String array3 = "numbers3";
		display(numbers3, array3);
		
		//display no duplicates and sorted 
		System.out.println("\n*******************************");
		System.out.println("No Duplicates and Sorted");
		System.out.println("*******************************");
		
		//remove duplicates and sort array1 and make new array
		int[] noDupeNumbers1 = createArrayWithoutDuplicates(numbers1);
		Arrays.sort(noDupeNumbers1);
		String noDupeArray1Name = "numbers1 - No Duplicate Values & Sorted";
		display(noDupeNumbers1, noDupeArray1Name);
		
		//remove duplicates and sort array1 and make new array
		int[] noDupeNumbers2 = createArrayWithoutDuplicates(numbers2);
		Arrays.sort(noDupeNumbers2);
		String noDupeArray2Name = "numbers2 - No Duplicate Values & Sorted";
		display(noDupeNumbers2, noDupeArray2Name);
		
		//remove duplicates and sort array1 and make new array
		int[] noDupeNumbers3 = createArrayWithoutDuplicates(numbers3);
		Arrays.sort(noDupeNumbers3);
		String noDupeArray3Name = "numbers3 - No Duplicate Values & Sorted";
		display(noDupeNumbers3, noDupeArray3Name);
		
		//display common elements in arrays
		System.out.println("\n*******************************");
		System.out.println("Finding Common Elements");
		System.out.println("*******************************");
		
		int[] array1And2Similar = findCommonElements(noDupeNumbers1, noDupeNumbers2);// common elements from arrays 1 & 2
		int[] array1And2And3Similar = findCommonElements(array1And2Similar, noDupeNumbers3);// common elements from arrays 1, 2, & 3
		String array1And2And3SimilarName = "Common Elements Between 3 Arrays";
		display(array1And2And3Similar, array1And2And3SimilarName);
		
	}// Main

	//displays all values of original arrays
	public static void display(int[] array, String arrayName) {		
		//method variable
		int[] numbers = array;
		//Display array
		System.out.printf("\n%s\n",arrayName);
		System.out.println("-----------------------------------------");
		for(int i = 0; i< numbers.length; i++) {
			System.out.println("array [" + i + "]	= " + numbers[i]);
		}
	}// display
	
	//create new array without duplicate values
	public static int[] createArrayWithoutDuplicates(int[] arrayWithDuplicates) {
		int newArrayLength = 0; // create variable for new arrays length
		int[] testArray = new int[arrayWithDuplicates.length]; // test array to check if values are equal
		//for loop to measure length for a new array without duplicates
		//and have test array store non duplicate values
		for(int i = 0; i < arrayWithDuplicates.length; i++) {
			boolean duplicate = false;
			for(int u = 0; u < testArray.length; u++) {
				if(testArray[u] == arrayWithDuplicates[i] ) {
					duplicate = true;
				}
			}
			if(!duplicate) {
				testArray[newArrayLength] = arrayWithDuplicates[i];
				newArrayLength++;
			}	
		}
		int[] outputArray = new int[newArrayLength];// create new array with set length that does not include duplicates
		// have the output array have the non duplicate values from the test array
		for(int i = 0; i < newArrayLength; i++) {
				outputArray[i] = testArray[i];
			}	
		return outputArray;
	}//createArrayWithoutDuplicates
	public static int[] findCommonElements(int[] array1, int[]array2) {
		int newArrayLength = 0;//create variable for new arrays length
		int[] testArray = new int[Math.min(array1.length, array2.length)];// test array to check if values are equal
		//for loop to test if values are equal, if so add value to test array and add to the final array length
		for(int i = 0; i < array1.length; i++) {
			for(int u = 0; u < array2.length; u++) {
				if(array2[u] == array1[i]) {
					testArray[newArrayLength] = array1[i];
					newArrayLength++;
				}
			}
		}
		int[] outputArray = new int[newArrayLength];//final array to output
		//add values from test array to the output array
		for(int i = 0; i < newArrayLength; i++) {
			outputArray[i] = testArray[i];
		}
		return outputArray;
	}// findCommonElements

}// Assignment 9
