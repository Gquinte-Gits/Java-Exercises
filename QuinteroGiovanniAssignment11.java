/*
 * Giovanni Quintero
 * CS1150 (M/W)
 * Due: Wed Nov 19, 2025
 * Assignment 11
 * Task 1: Create the Car objects as described below and place them into an array.  
 * Task 2: Display the cars at the start of the simulation.
 * Task 3: Simulate driving the cars until all the cars run out of gas.
 * Display the cars in the order in which they run out of gas.
 * Task 4: Display the cars at the end of the simulation.
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class QuinteroGiovanniAssignment11 {

	public static void main(String[] args) throws IOException {
		
		Car[] cars = new Car[5];// create cars array and allocate 5 indexes 
		//fill car array
		createCars(cars); 
		
		//print cars before simulation
		System.out.println("Cars at start of simulation");
		printCars(cars);
		
		//run simulation
		System.out.println("\nAll cars are ready - start the simulation");
		simulation(cars);
		
		//print cars after simulation
		System.out.println("\nCars at end of simulation");
		printCars(cars);
		
		//print location of file for simulation
		writeCarDetailsToFile(cars);
		
	}//main
	
	public static void createCars(Car[] cars) {
		cars[0] = new Car("Donkey", "Totota Tundrea", 15, 8, 34000);
		cars[1] = new Car("Fiona", "Audi Q7", 21, 10 , 7110);
		cars[2] = new Car("Shrek", "Jeep CJ5", 14, 5, 11800);
		cars[3] = new Car("Farquaad", "Smart Car", 42 , 4, 82700);
		cars[4] = new Car("Dragon", "Chevy Suburban", 12, 30, 150245);
	}//createCars
	
	public static void printCars(Car[] cars) {
		System.out.println("-------------------------------------------------------------------------");
		System.out.println("Owner \t\t Model \t\t MPG \t Gallons \t Mileage");
		System.out.println("-------------------------------------------------------------------------");
		for(int i = 0; i < cars.length; i++) {
			System.out.printf("%-11s\t%-11s\t%-10.2f%-12.2f\t%.2f\n", cars[i].getOwner(), cars[i].getModel(), cars[i].getMPG(),
							cars[i].getFuelGauge().getGallons(), cars[i].getOdometer().getMileage());
		}
		
	}//printCars
	
	public static boolean areAllCarsOutOfGas(Car[] cars) {
		for(int i = 0; i < cars.length; i++) {
			if(!cars[i].getFuelLevel().equals("Empty")) {
				return false;
			}
		}
		return true;
		
	}//areAllCarsOutOfGas
	
	/*
	 * method simulate all cars driving till they run out of gas
	 * does this by first checking if a single car at all has enough gas to drive through
	 * an iteration of the simulation
	 * then the simulation goes through each car individually to make sure it has enough gas
	 * for a simulation, if so it goes through once and updates all values, if not car is be considered
	 * empty and added to the carsOutOfGas array
	 * once all cars finish simulating the owner is printed out in order of who ran out of gas first
	 */
	public static void simulation(Car[] cars) {
		Car[] carsOutOfGas = new Car[cars.length]; //array for cars to be added to once they run out of gas
		int outIndex = 0;// index number for array
		
		double iteration = 25.0;//miles in each simulation iteration
		
		boolean allCarsAreEmpty = false;// check if all cars are empty
		//simulation
		while(!allCarsAreEmpty) {
			for(int i = 0; i < cars.length; i++) {
				if(cars[i].getFuelLevel().equals("Has Gas")) {
					double gallonsNeededForIteration = (iteration / cars[i].getMPG());
					FuelGauge carsFuelGauge = cars[i].getFuelGauge();
					double currentGallons = carsFuelGauge.getGallons();
					if(currentGallons >= gallonsNeededForIteration) {
						carsFuelGauge.updateGallons(gallonsNeededForIteration);
						Odometer carsOdometer = cars[i].getOdometer();
						carsOdometer.updateMiles(iteration);
					}
					else {
						carsOutOfGas[outIndex] = cars[i];
						outIndex++;
						cars[i].setFuelLevel("Empty");
					}
				}//if car has gas
			}// for loop checking each car
			allCarsAreEmpty = areAllCarsOutOfGas(cars);
		}//while cars have gas have simulation going
		//printout owners in order of who ran out of gas first
		System.out.println("The cars ran out of gas in this order:");
		System.out.println("-------------------------------------------------------------------------");
		for(int i = 0; i < carsOutOfGas.length; i++) {
			if(carsOutOfGas[i] != null) {
				System.out.println("Ran out of gas: " + carsOutOfGas[i].getOwner());
			}
			
		}
	}//simulation
	
	
	public static void writeCarDetailsToFile(Car[] cars) throws IOException {
		
		// Setup the file reference variable to refer to the text file.
		// Assignment11.txt is the file that will be created on your hard drive.
		File fileName = new File("Assignment11.txt");
		
		// Create the file that the cars will be written to. 
		// This means: connect Assignment11.txt on your hard drive to the 
		// variable resultsFile in the code.
		PrintWriter resultsFile = new PrintWriter (fileName);
		
		// Write the details for each car to the file
		resultsFile.println("Car Details");
		for (int i = 0; i < cars.length; i ++) {
		   resultsFile.println(cars[i].getOwner());
		   resultsFile.println(cars[i].getModel());
		   resultsFile.println(cars[i].getMPG());
		   resultsFile.println(cars[i].getFuelGauge().getGallons());
		   resultsFile.println();
		}
		resultsFile.close();

		// This code shows where the file is located on your hard drive. 		
		// Locate the file in your CS1150 eclipse workspace on your hard drive.
		// Compare the file contents to what is in the above code.
		System.out.println("\nFind the file here " + fileName.getAbsolutePath());
		System.out.println();


		
	}//writeCarDetailsToFile

}//assignment 11

class Car{
	// car instance variables
	private String owner;
	private String model;
	private double mpg;
	private String fuelLevel;
	private Odometer odometer;
	private FuelGauge fuelGauge;
	//constructor
	public Car(String owner, String model, double mpg, double gallons, double mileage) {
		this.owner = owner;
		this.model = model;
		this.mpg = mpg;
		fuelLevel = "Has Gas";
		odometer = new Odometer(mileage);
		fuelGauge = new FuelGauge(gallons);	
	}
	//getters for instance variables
	public String getOwner() {
		return owner;
	}

	public String getModel() {
		return model;
	}
	
	public double getMPG() {
		return mpg;
	}
	
	public String getFuelLevel() {
		return fuelLevel;
	}
	
	public Odometer getOdometer() {
		return odometer;
	}
	public FuelGauge getFuelGauge() {
		return fuelGauge;
	}
	//setter for fuel level
	public void setFuelLevel(String setFuel) {
		fuelLevel = setFuel;
	}
}// car

class FuelGauge{
	//instance variable
	private double gallons;
	
	//constructor
	public FuelGauge(double gallons) {
		this.gallons = gallons;
	}
	
	//getter
	public double getGallons() {
		return gallons;
	}
	
	// subtract gallons used from total gallons, prevents negatives and sets to 0
	public void updateGallons(double gallonsUsed) {
		
		if(gallons >= gallonsUsed) {
			gallons -= gallonsUsed;
		}
		else {
			gallons = 0;
		}
		
	}
}// FuelGauge

class Odometer{
	
	//instance variable
	private double mileage;
	
	//constructor
	public Odometer(double mileage){
		this.mileage = mileage;
	}
	
	//getter
	public double getMileage() {
		return mileage;
	}
	
	//miles traveled get added to total miles
	public void updateMiles(double milesTraveled) {
		mileage += milesTraveled;
	}
}// OdoMeter 
