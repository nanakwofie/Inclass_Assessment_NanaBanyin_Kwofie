import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //task 1
        System.out.println(" ");
        System.out.println(" ");
        int[] array = {2,5,8,3,4,6,10,15,20,1,11};
        Scanner input = new Scanner(System.in);
        System.out.print("Enter index: ");
        int index =0;
        int userInput = input.nextInt();
        for (int i = 0; i<=array.length - 1;i++ ){
            if (userInput == array[i]){
                index = i;
            }
        }
        System.out.println("the index of "+userInput+" is: "+index);


        //task 2
        System.out.println(" ");
        System.out.println(" ");
        int[] copyOfArray = array.clone();
        System.out.print("enter value 1: ");
        int userInputOne = input.nextInt();
        System.out.print("enter value 2: ");
        int userInputTwo = input.nextInt();
        for (int i = 0; i<=copyOfArray.length - 1;i++){
            if (userInputOne == copyOfArray[i]){
                copyOfArray[i] = userInputTwo;
            }
            else if (userInputTwo == copyOfArray[i]){
                copyOfArray[i] = userInputOne;
            }
        }
        System.out.print("swapped numbers : ");
        System.out.println(Arrays.toString(copyOfArray));
//        System.out.println(Arrays.toString(array));


        //task 3
//      sort an array in ascending and descending order
        //ascending
        System.out.println(" ");
        System.out.println(" ");

        int[] sortAscending= array.clone();
        int valueA = 0;
        for (int i = 0; i<sortAscending.length - 1; i++){
            for (int j = 0; j<sortAscending.length - i - 1; j++){
                if (sortAscending[j] > sortAscending[j + 1]){
                    valueA = sortAscending[j];
                    sortAscending[j] = sortAscending[j + 1];
                    sortAscending[j + 1] = valueA;
                }
            }
        }
        System.out.println("Ascending order : " + Arrays.toString(sortAscending));


        //descending

        int[] sortDescending = array.clone();
        int valueD = 0;
        for (int i = 0; i < sortDescending.length - 1; i++){
            for (int j = 0; j < sortDescending.length - i - 1; j++){
                if (sortDescending[j]<sortDescending[j + 1]){
                    valueD = sortDescending[j];
                    sortDescending[j] =sortDescending[j + 1];
                    sortDescending[j + 1] = valueD;
                }

            }
        }
        System.out.println("Descending order : " + Arrays.toString(sortDescending));


//        task 4
//        linear search
        System.out.println(" ");
        System.out.println(" ");
        System.out.print("Reference : ");
        System.out.println(Arrays.toString(array));
        System.out.print("Enter a number to search(linear search) : ");
        int userInputLinear = input.nextInt();
        int indexForLinear = 0;
        for (int i = 0; i <= array.length - 1; i++){
            if (array[i] == userInputLinear){
                indexForLinear = i;
                break;
            }
        }
        System.out.println(userInputLinear+" was found at index: " + indexForLinear);


//        task 5
//        binary search
        System.out.println(" ");
        System.out.println(" ");
        int[] sortArray = sortAscending.clone();
        System.out.print("Reference : ");
        System.out.println(Arrays.toString(sortArray));
        System.out.print("Enter number to search(binary search) : ");
        int userInputBinary = input.nextInt();
        int leftValue = 0;
        int rightValue = sortArray.length - 1;
        int indexForBinary =0;
        while (leftValue <=rightValue){
            int middleValue = ((leftValue+rightValue) / 2);
            if (sortArray[middleValue] == userInputBinary){
                indexForBinary = middleValue;
                break;
            } else if (sortArray[middleValue] < userInputBinary){
                leftValue = middleValue + 1;
            } else {
                rightValue = middleValue - 1;
            }
        }
        System.out.println(userInputBinary+" was found at index: " + indexForBinary);
    }
}