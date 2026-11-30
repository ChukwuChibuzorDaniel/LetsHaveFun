import java.util.Arrays;
import java.util.Scanner;


public class ArraysOfNumbers{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
int[] numbers = new int[5];

for(int counter=0; counter<numbers.length; counter++){
System.out.print("Enter a number: ");
int number = input.nextInt();
numbers[counter] = number;
}
//numbers[0]=10;
//numbers[1]=20;
//numbers[3]=30;
//numbers[4]=40;
//numbers[5]=50;

for(int number:numbers){
System.out.print(number + " ");}

for(int count=0; count<numbers.length; count++){
  System.out.print(numbers[count]);}
  
System.out.print(Arrays.toString(numbers));
 
 
}

}

