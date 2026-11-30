//ARRAY SNACK 27112026
import java.util.Arrays;
import java.util.Scanner;

//QUESTION 1: A method to check the largest and smallest elements in an array

public class ArraySnack{                            //ARRAY SNACK CLASS 

  public static int[] smallestLargestElementArray(int[] numbers, int count){    //METHOD FOR QUESTION 1
    int largestElement = numbers[0];
    int smallestElement = numbers[0];
    int[] outputValue = new int[2];
    
    for(int index=1; index<count; index++){
    if(numbers[index]>largestElement){
    largestElement = numbers[index];
    }
    if(numbers[index]<smallestElement){
    smallestElement = numbers[index];
    }
    }
    outputValue[0] = smallestElement;
    outputValue[1] = largestElement;
    
    return outputValue;
    }
    
  public static int[] reversedArray(int[] numbers, int count){        //METHOD FOR QUESTION 2
    int[] reversedNumbers = new int[count];
    int reversedIndex=0;
    for(int index=count-1; index>=0; index--){
    reversedNumbers[reversedIndex] = numbers[index];
    reversedIndex+=1;
    }
    return reversedNumbers;
    }
    
  public static boolean numberIsInArray(int[] numbers, int guess, int count){  //METHOD FOR QUESTION 3
    boolean response = false;
    for(int number1:numbers){
    if(number1==guess){
    response=true;
    return response;
    }   
    }
    return response;
    }
    
  public static int[][] evenOddIndices(int[] numbers){    //METHOD FOR QUESTIONS 4 & 5
    int newArrayInnerSize = (numbers.length/2) + 1;
    int[][] newArray = new int[2][newArrayInnerSize];
    
    int newArrayInnerIndex=0;
  
    for(int index=0; index<=numbers.length-1; index+=2){
    newArray[0][newArrayInnerIndex]= numbers[index];
    newArrayInnerIndex+=1;
    }
    newArrayInnerIndex=0;
    for(int index=1; index<=numbers.length-1; index+=2){
    newArray[1][newArrayInnerIndex]= numbers[index];
    newArrayInnerIndex+=1;
    } 
    return newArray;
    }
    
  public static void runningTotal(int []numbers){       //METHOD FOR QUESTION 6
    int runningTotal=0;
    for(int index=0; index<numbers.length; index++){
    runningTotal+=numbers[index];
    System.out.printf("Current Total @ Index %d = %d \n", index, runningTotal) ;
    }
    }
    
  public static String isPalindrome(String[] names, int countOne){  //METHOD FOR QUESTION 7
    String[] reversedNames = new String[countOne];
    String storedNames =" ";
    String storedReversedNames=" ";
    int reversedIndex=0;
    
    for(int index=countOne-1; index>=0; index--){
    reversedNames[reversedIndex]=names[index];
    reversedIndex+=1;
    }
    for(String name:names){
    storedNames+=name;
    }
    for(String name:reversedNames){
    storedReversedNames+=name;
    }
    
    if(storedNames.equalsIgnoreCase(storedReversedNames)){
    return "The string array IS a palindrome";
    };
    return "The string array IS NOT a palindrome";
    }
    
    
    public static void sumElementsInArray(int[]numbers, int count){   //METHOD FOR QUESTION 8
    int sumForLoop=0;
    int sumWhileLoop=0;
    int sumDoWhileLoop=0;
    int counterWhile=0;
    int counterDoWhile=0;
    
    for(int index=0; index<count; index++){
    sumForLoop+=numbers[index];
    }
    //return sum;
    
    //System.out.print(index);
    while(counterWhile<count){
    sumWhileLoop+=numbers[counterWhile];
    counterWhile+=1;
    if(counterWhile>=count){
    break;
    }
    }
    //return sum;
    do{sumDoWhileLoop+=numbers[counterDoWhile];
    counterDoWhile+=1;
    if(counterDoWhile>=count+1){
    break;
    }
    }
    while(counterDoWhile<count);
    
    System.out.print("FOR LOOP SUM: " + sumForLoop + "\n" + "WHILE LOOP SUM: "  + sumWhileLoop + "\n" + "DO WHILE LOOP SUM: " + sumDoWhileLoop);
    
    }
    
    
    
    public static String[] convertIntArrayToString(int[] numbers, int count){   //METHOD FOR CONVERTING int[] to String[]. This is needed to answer QUESTIONS 9 & 10
    String[] convertedInt = new String [count];
    int conversionIndex=0;
    for(int index=0; index<count; index++){
    convertedInt[index] = Integer.toString(numbers[index]);
    conversionIndex+=1;
    }
    return convertedInt;
    
    }
    
    public static void concatenateArrays(String[] convertedIntToString, String[] names, int count, int countOne){     //METHOD FOR QUESTION 9 & 10
    
    String[] concatenatedArrays = new String [count + countOne];
    String[] alternateConcatenatedArrays = new String [count + countOne];
    int concatenationIndex=0; 
   
    for(int index=0; index<count; index++){
    concatenatedArrays[concatenationIndex]=convertedIntToString[index];
    concatenationIndex+=1;
    }
    for(int index=0; index<countOne; index++){
    concatenatedArrays[concatenationIndex]=names[index];
    concatenationIndex+=1;
    }
    
    concatenationIndex=0;
    for(int index=0; index<count; index++){
    alternateConcatenatedArrays[concatenationIndex]=convertedIntToString[index];
    concatenationIndex+=2;
    if(concatenationIndex>=count+countOne){
    break;
    }
    }
    
    concatenationIndex=1;
    for(int index=0; index<countOne; index++){
    alternateConcatenatedArrays[concatenationIndex]=names[index];
    concatenationIndex+=2;
    if(concatenationIndex>=count+countOne){
    break;
    }
    }
    System.out.println("The Concatenated Array is given below: ");
    System.out.println(Arrays.toString(concatenatedArrays ));
    System.out.println();
    System.out.println("The ALTERNATING INDEX Concatenated Array is given below: ");
    System.out.println(Arrays.toString(alternateConcatenatedArrays ));
    
    } 
    
    public static char[] arrayOfUserInput(String userInput){  //METHOD FOR QUESTION 11
    char[] arrayOfCharacters = new char[userInput.length()];
    
    for(int index=0; index<userInput.length(); index++){
    arrayOfCharacters[index]=userInput.charAt(index);
    }
    return arrayOfCharacters;
    }
    
    
    

  public static void main(String[] args){     //MAIN METHOD
    Scanner input = new Scanner(System.in);
    Scanner stringInput = new Scanner(System.in);
    
    System.out.print("Set the size of the int[] array: ");
    int count = input.nextInt();
    int[] numbers = new int[count];
    
    for(int index=0; index<count; index++){
    System.out.print("Input an integer: ");
    numbers[index]=input.nextInt();
    }
    System.out.print("The elements in the array are:\n");
    for(int number: numbers){
    System.out.print(number + " ");}
    
    //Question 1: Finding the smallest and largest elements in an array
    int[]resultQuestionOne = smallestLargestElementArray(numbers, count);     //ANSWER TO QUESTION 1
    System.out.println("\n");
    System.out.print("The smallest and largest elements in the array are:\n");
    System.out.print("SMALLEST: "+resultQuestionOne[0] + "\n");
    System.out.println("LARGEST: "+resultQuestionOne[1] + "\n");
    
    //Question 2: Reversing an array with a method
    System.out.print("The elements in the REVERSED array are: ");
    int[] resultQuestionTwo=reversedArray(numbers, count);            //ANSWER TO QUESTION 2
    for(int index=0; index<resultQuestionTwo.length; index++){
    System.out.print(resultQuestionTwo[index] + " ");
    }
    
    //Question 3: Checks if an element occurs in an array
    System.out.print("\n");
    System.out.print("\nGuess a number in the array: ");
    int guess = input.nextInt();
    
    boolean resultQuestionThree = numberIsInArray(numbers, guess, count); //ANSWER TO QUESTION 3
    System.out.printf("%d is in the array. True or False? %B!%n", guess, resultQuestionThree);
    
    
    //Question 4 & 5: Using a method to return elements in the even and odd positions of an array
    //System.out.print(Arrays.deepToString(evenOddIndices(numbers))); // An alternate way to output ANSWER TO QUESTION 4 & 5
    System.out.println("\n");                                         
    String key = "Elements In Even Indices are: ";
    for(int[] numberList:evenOddIndices(numbers)){      //ANSWERS TO QUESTIONS 4 & 5
    System.out.println(key + " " + Arrays.toString(numberList) );
    key = "Elements In Odd Indices are: ";
    }
    System.out.println();
    
    //Question 6: Computing the running totals of an array
    runningTotal(numbers);    //ANSWER TO QUESTION 6
    System.out.println();
    
    
    //Question 7: Creating a string array and checking if it is a palindrome
    System.out.println("LET'S CREATE A string[] ARRAY");
    System.out.print("Enter the size of your string array: ");
    int countOne = input.nextInt();
    
    String[] names = new String[countOne];
    
    System.out.println();
    for(int index=0; index<countOne; index++){
    System.out.print("Type a name and press enter: ");
    names[index] = stringInput.nextLine();
    }
    System.out.println();
    String resultQuestionSeven = isPalindrome(names, countOne);   //ANSWER TO QUESTION 7
    System.out.printf("%s%n", resultQuestionSeven);
    
    //Question 8: Using For-loop, While-loop and Do-While loop to sum elements in an array
    System.out.println();
    sumElementsInArray(numbers, count);   //ANSWER TO QUESTION 8
    System.out.println();
    
    
    //Questions 9 & 10: A method that concatenates 2 arrays
    System.out.println();
    String[] convertedIntToString=convertIntArrayToString(numbers, count);
    
    concatenateArrays(convertedIntToString, names, count, countOne);    //ANSWER TO QUESTIONS 9 & 10
    
    //Question 11: Creating an array from the digits/characters of a number/word
    System.out.println();
    System.out.print("Input a word or a number: ");
    String userInput=stringInput.nextLine();
    
    char[] wordToArray=arrayOfUserInput(userInput);
    System.out.print(Arrays.toString(wordToArray));   //ANSWER TO QUESTION 11
    
    
}
} 



