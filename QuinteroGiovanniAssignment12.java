/*
 * Giovanni Quintero
 * CS1150 (M/W)
 * Due: Wed Dec 3, 2025
 * Assignment 12
 * This assignment is an opportunity to work with objects using inheritance and polymorphism. 
 *  Write a program that creates one superclass (parent), several subclasses (child),
 *  and use polymorphism.  Write code to create the following class hierarchy in your program.
 */
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class QuinteroGiovanniAssignment12 {

	public static void main(String[] args) throws IOException {
		
		//import animal text file
		File inputFileName = new File("Animals.txt");
		//create scanner for file
		Scanner inputFile = new Scanner (inputFileName);

		//animal amount int from file
		int animalAmount = inputFile.nextInt();
		//make array based on length in file
		Animal[] animalArray = new Animal[animalAmount];
		
		//fills array with all information of all animals in file
		for(int i = 0; i < animalArray.length; i++) {
			
			// variables for file information
			String type = inputFile.next();
			String name = inputFile.next().trim();
	        String food = inputFile.next().trim();
	        int weight = inputFile.nextInt();
	        int sleep = inputFile.nextInt();
            String location = inputFile.nextLine().trim();
             
            //empty animal array
            Animal newAnimal = null;
            
            //chooses what class to use based on what is in file
            if(type.equals("Bear")) {
            	newAnimal = new Bear(name, food, weight, sleep, location);
            }
            else if(type.equals("Elephant")) {
            	newAnimal = new Elephant(name, food, weight, sleep, location);
            }
            else if(type.equals("Monkey")) {
            	newAnimal = new Monkey(name, food, weight, sleep, location);
            }
            else if(type.equals("Sloth")) {
            	newAnimal = new Sloth(name, food, weight, sleep, location);
            }
            //add animal to array
			 animalArray[i] = newAnimal;
		}
		//stops reading file
		inputFile.close();
		
		// printout all information 
		for(int i = 0; i< animalArray.length; i++) {
			
			//check what type of animal is being tested
	        if (animalArray[i] instanceof Bear)
	            System.out.println("Animal[" + i + "] is a Bear");
	        else if (animalArray[i] instanceof Elephant)
	            System.out.println("Animal[" + i + "] is a Elephant");
	        else if (animalArray[i] instanceof Monkey)
	            System.out.println("Animal[" + i + "] is a Monkey");
	        else if (animalArray[i] instanceof Sloth)
	            System.out.println("Animal[" + i + "] is a Sloth");

	        //print out current animal
	        System.out.println(animalArray[i].toString());
	        animalArray[i].eat();
	        animalArray[i].sleep();
	        animalArray[i].swim();
	        System.out.println("");
		}
	}// main

}// Assignment12

/*
 * creates animals that have a name, food type, weight, sleep time, and location
 * animals all also eat, sleep, and swim
 */
class Animal{
	// private data fields
	private String name;
	private String food;
	private int weight;
	private int sleep;
	private String location;
	
	public Animal() {
		
	}
	
	public Animal(String name, String food, int weight, int sleep, String location) {
		this.name = name;
		this.food = food;
		this.weight = weight;
		this.sleep = sleep;
		this.location = location;
	}
	
	//getters
	public String getName() {
		return name;
	}//getName
	public String getFood() {
		return food;
	}//getFood
	public int getWeight() {
		return weight;
	}//getWeight
	public int getSleep() {
		return sleep;
	}//getSleep
	public String getLocation() {
		return location;
	}//getLocation
	
	//action methods
	public void eat() {
		System.out.println("Animal is eating");
	}//eat
	public void sleep() {
		System.out.println("Animal is sleeping");
	}//sleep
	public void swim() {
		System.out.println("Animal is swimming");
	}//swim
	
}// Animal

/*
 * bears are a kind of animal that eat, sleep, swim in their own way
 */
class Bear extends Animal{
	
	public Bear() {
		super();
	}
	public Bear(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
		
	}
	
	// override methods 
	@Override
	public void eat() {
		System.out.println("Bear is eating " + getFood() );
	}//eat
	@Override
	public void sleep() {
		System.out.println("Bear is sleeping for " + getSleep() + " hours");
	}//sleep
	@Override
	public void swim() {
		System.out.println("Bear is swimming");
	}//swim
	//print information 
	@Override
	public String toString() {
		return "Bear: Name: " + getName() + " - Weight: " + getWeight() + 
				" lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
}// Bear

/*
 * Elephants are a kind of animal that sleep in their own way
 */ 

class Elephant extends Animal{
	
	public Elephant() {
		super();
	}
	public Elephant(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	
	//override methods
	@Override
	public void sleep() {
		System.out.println("Elephant is sleeping for " + getSleep() + " hours");
	}//sleep
	
	//print information 
	@Override
	public String toString() {
		return "Elephant: Name: " + getName() + " - Weight: " + getWeight() + 
				" lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
}// Elephant

/*
 * Monkeys are a kind of animal that eat and swim in their own way
 */
class Monkey extends Animal{
	public Monkey() {
		super();
	}
	public Monkey(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);

	}
	
	//override methods 
	@Override
	public void eat() {
		System.out.println("Monkey is eating " + getFood());
	}//eat
	@Override
	public void swim() {
		System.out.println("Monkey is swimming");
	}//swim
	
	//print information 
	@Override
	public String toString() {
		return "Monkey: Name: " + getName() + " - Weight: " + getWeight() + 
				" lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
}//Monkey

/*
 * sloths are a kind of animal that eat, sleep, swim like all other animals 
 */
class Sloth extends Animal{
	public Sloth() {
		super();
	}
	public Sloth(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	//print information 
	@Override
	public String toString() {
		return "Sloth: Name: " + getName() + " - Weight: " + getWeight() + 
				" lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
}// Sloth
