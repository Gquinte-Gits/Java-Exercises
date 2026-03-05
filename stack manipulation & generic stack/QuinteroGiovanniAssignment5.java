/*
* Giovanni Quintero
* CS1450 (T/TH)
* Due: Thur Mar 5, 2026
* Assignment 5
* In this assignment first create a stack of numbers then create one method that removes the odd numbers
* while keeping the stack in same order, then the other method prints the stacks contents without changing order
* after this create a generic stack class, then with that create a generic stack of ints and strings. read from the provided
* files to fill them up, then use generic print method, generic removesmallest, generic move to bottom, to manipulate stacks and display info
*/

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class QuinteroGiovanniAssignment5 {

	public static void main(String[] args) throws IOException {

        //part 1 - create a JCF stack, remove odd values, and print
        int[] numbers ={7, 2, 4, 3, 5, 1, 6, 8, 9};
        Stack<Integer> partOneStack = new Stack<>();
        for (int i = 0; i < numbers.length ; i++) {
            partOneStack.push(numbers[i]);
        }
        System.out.println("Stack After Odd Values Are Removed");
        System.out.println("------------------------------------");
        removeOddValues(partOneStack);
        printStack(partOneStack);

        //part 2 - create generic stack, fill, sort, and move value to bottom
        GenericStack <Integer> partTwoStack = new GenericStack<>();

        //fill stack with values from file
        File numberFile = new File("Numbers.txt");
        Scanner readNumbers = new Scanner(numberFile);
        while (readNumbers.hasNext()){
            partTwoStack.push(readNumbers.nextInt());
        }
        readNumbers.close();
        //print stack
        System.out.println("Values read from file and pushed onto number stack:");
        System.out.println("------------------------------------------------------");
        printStack(partTwoStack);

        //sort stack and print
        sortStack(partTwoStack);
        System.out.println("Number Stack sorted - smallest to highest:" );
        System.out.println("------------------------------------------------------");
        printStack(partTwoStack);

        //user picks value to move to top of stack
        Scanner userInput = new Scanner(System.in);
        //ask user until value they chose has been moved
        int value = 0;
        boolean moved = false;
        while (!moved){
            System.out.println("Enter value to move to bottom of integer stack: ");
            value = userInput.nextInt();
            if(moveToBottom(partTwoStack,value)){
                moved = true;
            }
            else {
                System.out.println("The value " + value +" is not on the stack");
            }
        }

        //print moved value stack
        System.out.println("Number Stack - move "+ value +" to bottom of stack:" );
        System.out.println("------------------------------------------------------");
        printStack(partTwoStack);

        //part 2.1- repeat part 2 but with strings
        GenericStack <String> stringStack = new GenericStack<>();
        //fill stack with strings
        File stringFile = new File("Strings.txt");
        Scanner readString = new Scanner(stringFile);
        while (readString.hasNext()){
            stringStack.push(readString.nextLine());
        }
        readString.close();
        //print stack
        System.out.println("Values read from file and pushed onto string Stack:" );
        System.out.println("------------------------------------------------------");
        printStack(stringStack);
        //sort stack and print
        sortStack(stringStack);
        System.out.println("String Stack sorted - alphabetical order:" );
        System.out.println("------------------------------------------------------");
        printStack(stringStack);
        //ask user until value they chose has been moved
        String animal = null;
        moved = false;
        while (!moved){
            System.out.println("Enter string to move to bottom of string stack: ");
            animal = userInput.next();
            if(moveToBottom(stringStack,animal)){
                moved = true;
            }
            else {
                System.out.println("The value " + animal +" is not on the stack");
            }
        }
        //print moved value stack
        System.out.println("String Stack - move  "+ value +" to bottom of stack:" );
        System.out.println("------------------------------------------------------");
        printStack(stringStack);
        userInput.close();

	}//main
	 //Part 1 Methods:
    //Removes all the odd values of stack sent in and keeps values in original order
    public static void removeOddValues (Stack<Integer> stack){

        Stack<Integer> tempStack = new Stack<>();
        //remove odd values and add even to temp stack
        while(!stack.isEmpty()){
            if((stack.peek() % 2) == 0 ){
                tempStack.push(stack.pop());
            }
            else {
                stack.pop();
            }
        }
        //add values back to original stack
        while(!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
    }//removeOddValues

    //prints out all values from stack but maintains its original order and contents sent in
    public static void printStack(Stack<Integer> stack){
        Stack<Integer> tempStack = new Stack<>();
        //prints stack contents and fills temp stack
        while(!stack.isEmpty()){
            int stackNum = stack.pop();
            tempStack.push(stackNum);
            System.out.println(stackNum);

        }
        //refill original stack with contents
       while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
    }//printStack

    //part 2 Methods:
    // generic print contents of stack without changing values
    public static <E> void printStack(GenericStack<E> stack){
        GenericStack <E> tempStack = new GenericStack<>();
       //fill temp stack and print values
        while(!stack.isEmpty()){
            E stackValue = stack.pop();
            tempStack.push(stackValue);
            System.out.println(stackValue);
        }
        //refill original stack
        while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
    }//printStack

    //sorts the stack with the smallest value on top
    public static <E extends Comparable<E>> void sortStack(GenericStack<E> stack){
        GenericStack <E> tempStack = new GenericStack<>();
        //add remove smallest and add to temp stack
        while (!stack.isEmpty()){
            E smallest = removeSmallest(stack);
            tempStack.push(smallest);
        }
        //adds values back to original stack
        while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
    }//sortStack

    //removes the smallest value from stack and returns
    public static <E extends Comparable<E>> E removeSmallest(GenericStack<E> stack){
        GenericStack <E> tempStack = new GenericStack<>();
        E smallest = stack.pop();
        tempStack.push(smallest);
        //find the smallest value by comparing the values
        while(!stack.isEmpty()){
            E current = stack.pop();
            if(current.compareTo(smallest) < 0) {
                smallest = current;
            }
            tempStack.push(current);
        }
        //fill original stack without the smallest number
        boolean smallestRemoved = false;
        while (!tempStack.isEmpty()){
            E testValue = tempStack.pop();
            if(testValue.equals(smallest) && !smallestRemoved) {
                smallestRemoved = true;
            }
            else{
                stack.push(testValue);
            }
        }
        return smallest;
    }//removeSmallest

    //moves specified value to the bottom of the stack
    public static <E> boolean moveToBottom(GenericStack<E> stack, E valueToMove){
        GenericStack <E> tempStack = new GenericStack<>();
        boolean moved = false;
        //finds and removes the value to remove from stack and adds everything to a temp stack
        while (!stack.isEmpty()){
            E testValue = stack.pop();
            if(!moved && testValue.equals(valueToMove)){
                moved = true;
            }
            else {
                tempStack.push(testValue);
            }
        }
        //once value has been removed add it to the bottom of the stack
        if(moved){
            stack.push(valueToMove);
        }
        //refills original stack without the value to move since its already been added
        while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
        return moved;
    }//moveToBottom

}//assignment5
class GenericStack<E>{
    private ArrayList<E> list;

    public GenericStack(){
    list = new ArrayList<>();
    }
    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int getSize(){
        return list.size();
    }
    public E peek(){
        return list.get(list.size() -1);
    }
    public E pop(){
        return list.remove(list.size() -1);
    }
    public void push(E value){
        list.add(value);
    }

}//GenericStack

