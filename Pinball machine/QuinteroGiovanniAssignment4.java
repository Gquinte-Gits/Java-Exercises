/*
 * Giovanni Quintero
 * CS1450 (T/TH)
 * Due: Thur Feb 26, 2026
 * Assignment 4
 * 
 * In this assignment assume there are two test files, one for all the targets in a pinball machine
 * and another with the cooridinates of a machine to "play" the game if there is a target in the coord
 * add to score.
 * For the assignment create 2 classes 1 for a pinball machine and one for the target, use information from the files to 
 * create obects and use methods to play organize and display information from the files and the pinball machine 
 */



import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;


public class QuinteroGiovanniAssignment4 {

	public static void main(String[] args) throws IOException {
		//create file and scanner for the Targets file
        File pinballFile = new File("PinballMachineTargets.txt");
        Scanner inputFile = new Scanner(pinballFile);

        //read the rows and columns for this machine and create a new machine
        int rows = inputFile.nextInt();
        int columns = inputFile.nextInt();
        PinballMachine machine = new PinballMachine(rows, columns);

        //read the rest of the file and create all targets, then add them to the machine
        while(inputFile.hasNext()) {
          int row = inputFile.nextInt();
          int column = inputFile.nextInt();
          String type = inputFile.next();
          int id = inputFile.nextInt();
          int points = inputFile.nextInt();

          Target target = new Target(type, id, points);
          machine.addTarget(row, column, target);
        }
        inputFile.close();

        //display machine information
        machine.displayPlayingField();

        //create file for playing game and printout the play state
        File playFile = new File("Play.txt");
        machine.play(playFile);

        printTargetsByHit(machine);



	}//main
	
	//places all targets from playing field into an array list then uses collections to sort then prints them from
    //the lowest hit to the highest hit
    public static void printTargetsByHit(PinballMachine machine){

        ArrayList<Target> targetList = new ArrayList<>();
        for (int i = 0; i <machine.getNumRows() ; i++) {
            for (int j = 0; j < machine.getNumColumns() ; j++) {
                Target temp = machine.getTarget(i, j);
                if(temp != null) {
                    targetList.add(temp);
                }
            }
        }

        Collections.sort(targetList);
        System.out.println("\n*********************************************************************");
        System.out.println("\t\t PINBALL MACHINE TAGET HIT REPORT");
        System.out.println("*********************************************************************");
        System.out.printf("%-10s %-5s%-7s  %10s\n", "Type", "Id", "Points", "Number Hits");
        System.out.println("*********************************************************************");

        for (int i = 0; i < targetList.size() ; i++) {
            System.out.println(targetList.get(i));
        }

    }//printTargetsByHit

}//assignment4
//class contains creation for pinball machine. Includes methods to display the playing field and the
class PinballMachine {
  private final int numRows;
  private final int numColumns;
  private final Target[][] playingField;

  public PinballMachine (int numRows, int numColumns){
      this.numRows = numRows;
      this.numColumns = numColumns;
      playingField = new Target[numRows][numColumns];
  }

  public int getNumRows() {
      return numRows;
  }

  public int getNumColumns() {
      return numColumns;
  }

  // adds a new target to the playing field
  public void addTarget(int row, int column, Target target){
      playingField[row][column] = target;
  }

  //returns a target, null if there is no target in specified location
  public Target getTarget(int row, int column) {

      if (playingField[row][column] == null) {
          return null;
      } else {

          return playingField[row][column];
      }
  }

  /*method prints out what the pinball machine looks like shows amount of rows
    and columns. Shows ---- if coordinate is empty, otherwise shows type of Target
   */
  public void displayPlayingField(){

      System.out.println("Set up targets in pinball machine...");
      for (int i = 0; i <numColumns ; i++) {
          System.out.printf("\t%3s %d", "Column", i);
      }
      System.out.println();
      for (int i = 0; i < numRows ; i++) {
          System.out.printf("%s %d\t", "Row", i);
          for (int j = 0; j < numColumns ; j++) {
              if (playingField[i][j] == null){
                  System.out.printf("%-11s \t", "--------");
              }
              else {
                  System.out.printf("%-11s \t", playingField[i][j].getType());
              }
          }
          System.out.println();
      }
  }

  //plays game by checking the play file, if a coordinate in the file hits a
  // target adds points and number of times hit then prints those results
  public void play(File playFileName) throws IOException{

      Scanner readFile = new Scanner(playFileName);
      int row = 0;
      int column = 0;
      int score = 0;
      Target currentTarget = null;

      System.out.println("\n----------------------------------------------------------");
      System.out.println("\t\t Simulate Pinball Game");
      System.out.println("----------------------------------------------------------");
      System.out.printf("%-15s %-5s%-5s  %-7s\n", "Target Hit", "ID", "Points", "Score");
      System.out.println("----------------------------------------------------------");
      while (readFile.hasNext()) {
          row = readFile.nextInt();
          column = readFile.nextInt();
          currentTarget = playingField[row][column];
          if(currentTarget != null){
              currentTarget.incrementHits();
              score += currentTarget.getPoints();
              System.out.printf("%-15s %-5d %-7d %-5d\n", currentTarget.getType(), currentTarget.getId()
                      ,currentTarget.getPoints(), score);
          }
      }
      readFile.close();

  }

}//PinballMachine

class Target implements Comparable<Target> {

  private final String type;
  private final int id;
  private final int points;
  private int numTimesHit;

  public Target(String type, int id, int points){
      this.type = type;
      this.id = id;
      this.points = points;
      numTimesHit = 0;
  }
  public String getType(){
      return type;
  }

  public int getId() {
      return id;
  }

  public int getPoints() {
      return points;
  }

  public int getNumTimesHit() {
      return numTimesHit;
  }

  public void incrementHits(){
      numTimesHit++;
  }

  //displays formatted string showing the type, id, points and times hit
  @Override
  public String toString(){
      return String.format("%-12s%-5d%-5d%7d", type, id, points, numTimesHit);
  }

  //implements compareTo by comparing the number of times hit of current target to another one
  @Override
  public int compareTo(Target otherTarget) {
      if(getNumTimesHit() > otherTarget.getNumTimesHit()) {
          return 1;
      }
      else if (getNumTimesHit() < otherTarget.getNumTimesHit()) {
          return -1;
      }
      else{
          return 0;
      }
  }
}//Target
