/*
	 * Giovanni Quintero
	 * CS1150 (M/W)
	 * Due: Wed Oct 28, 2025
	 * Assignment 8
	 * Write a program that creates two arrays:
	 * The 1ST array stores ski resort names
	 * The 2nd array stores snowfall amounts, where each snowfall amount corresponds to the ski resort at the same index in the first array.
	 */
public class QuinteroGiovanniAssignment8 {

	public static void main(String[] args) {
		
		//arrays
		String[] resorts = {"Vail", "Steamboat", "Wolf Creek", "Keystone", "Breckenridge", "Telluride", "Purgatory"}; 
		double[] snowfallAmounts = {189.2, 154.4, 430.2, 159.9, 184.6, 167.7, 260.20};
		
		displaySnowfallAmounts(resorts, snowfallAmounts);		
		
		//display total of all snowfalls
		double totalSnowfall = computeTotalSnowfall(snowfallAmounts);
		System.out.printf("\nTotal snowfall for all resorts is %.2f", totalSnowfall);
		
		//display average amount of snowfall 
		double averageSnowfall = computeAverageSnowfall(snowfallAmounts);
		System.out.printf("\nAverage snowfall for all resorts is %.2f\n", averageSnowfall);

		//display resort with most snowfall and snowfall amount
		int mostSnowValue = findResortWithMostSnowfall(snowfallAmounts);
		System.out.printf("\nSki resort with most snow is %s with %.2f inches per year\n\n" , resorts[mostSnowValue],snowfallAmounts[mostSnowValue]);
		
		//display resorts with above average snowfall
		displayResortsWithAboveAverageSnowfall(resorts, snowfallAmounts, averageSnowfall);
		
		//Dog section- create dog array
        System.out.println("\n\nMaking the dogs bark!");
        System.out.println("-------------------------------------");
        Dog[] dogArray = new Dog[5];
        
        //create 5 Dog objects
        Dog dog1 = new Dog("Rover", "woof woof");
        Dog dog2 = new Dog("Max", "arf arf arf");
        Dog dog3 = new Dog("Tiny", "yap yap yap");
        Dog dog4 = new Dog("Trooper", "ruff ruff ruff");
        Dog dog5 = new Dog("Magoo", "bow wow bow wow");

        //store Dog objects
        dogArray[0] = dog1;
        dogArray[1] = dog2;
        dogArray[2] = dog3;
        dogArray[3] = dog4;
        dogArray[4] = dog5;

        // Make dogs bark
        makeDogsBark(dogArray);
	}// main

	//displays a chart of resorts and snowfall amounts for each resort
	public static void displaySnowfallAmounts(String[] resorts, double[] snowfallAmounts) {
		//menu printout
		System.out.println("------------------------------");
		System.out.println("Resort \t\t Yearly Snowfall");
		System.out.println("------------------------------");
		for (int i = 0; i < resorts.length; i++) {
			String resortDisplay = resorts[i];
			double snowfallDisplay = snowfallAmounts[i];
			System.out.printf("%s\t\t%.2f\n",resortDisplay, snowfallDisplay);
		}
	}//displaySnowfallAmounts
	
	//add all snowfall amounts together
	public static double computeTotalSnowfall(double[] snowfallAmounts) {
		double totalSnowfall = 0;
		for(int i = 0; i < snowfallAmounts.length; i++) {
			totalSnowfall += snowfallAmounts[i];
		}
		return totalSnowfall;
	}//computeTotalSnowfall
	
	//calculate the average amount of snowfall
	public static double computeAverageSnowfall(double[] snowfallAmounts){
		double averageSnowfall = computeTotalSnowfall(snowfallAmounts) / snowfallAmounts.length;
		return averageSnowfall;
	}//computeAverageSnowfall
	public static int findResortWithMostSnowfall(double[] snowAmounts) {
		int maxSnow = 0;
        for (int i = 0; i < snowAmounts.length; i++) {
            if (snowAmounts[i] > snowAmounts[maxSnow]) {
                maxSnow = i;
            }
        }
        return maxSnow;
		
	}// findResortWithMostSnowfall
	//printout resorts and snowfall amount that are above average
	public static void displayResortsWithAboveAverageSnowfall(String[] resorts, double[] snowfallAmounts,double averageSnowfall) {
		
		for(int i = 0; i < resorts.length; i++) {
			if(snowfallAmounts[i] > averageSnowfall) {
				System.out.printf("%s gets %.1f inches which is above average%n",resorts[i], snowfallAmounts[i]);
			}
		}
	}//displayResortsWithAboveAverageSno
	// Makes each dog bark
    public static void makeDogsBark(Dog[] dogArray) {
        for (int i = 0; i < dogArray.length; i++) {
            System.out.println(dogArray[i].getName() + " barks like this: " + dogArray[i].getBark());
        }
    }
	}// Assignment 8
class Dog {
    private String name;
    private String bark;

    public Dog(String name, String bark) {
        this.name = name;
        this.bark = bark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBark() {
        return bark;
    }

    public void setBark(String bark) {
        this.bark = bark;
    }
}//dog


