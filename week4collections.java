package week_four_collections;

import java.util.Arrays;

public class Week4Collections {
	/*
	 Method name: subtractArray.
	 return type: integer;
	 parameter: 1 - an array of integers.
	 
	 description: Static method to subtract the first element from the last
	 			  no matter the size of the array.
	*/
	public static int subtractArray(int[] arr) {
		// Store the length of the array in length;
		int length = arr.length;
		// Return result of arr[length - 1] - arr[length - length];
		// First element minus last element;
		return arr[length - 1] - arr[0];
	}
	
	// iii method.
	public static void showItCanWorkForAllArrays() {
		// Create a few arrays.
		int[] array1 = new int[10];	// Size 10.
		int[] array2 = new int[20];	// Size 20.
		int[] array3 = new int[30]; // Size 30.
		
		// Populate all three arrays.
		// Array1 population.
		for(int i = 0; i < array1.length; i++) {
			array1[i] = i;
		}
		
		// Array2 population.
		for(int i = 0; i < array2.length; i++) {
			array2[i] = i;
		}
		
		// Array3 population
		for(int i = 0; i < array3.length; i++) {
			array3[i] = i;
		}
		System.out.println("\tArray 1: " + Arrays.toString(array1));
		System.out.println("\tArray 1 subtraction: " + subtractArray(array1));
		System.out.println("\tArray 2: " + Arrays.toString(array2));
		System.out.println("\tArray 2 subtraction: " + subtractArray(array2));
		System.out.println("\tArray 3: " + Arrays.toString(array3));
		System.out.println("\tArray 3 subtraction: " + subtractArray(array3));	
	}
	
	public static void main(String[] args) {
		//1. Create an array of int called ages that contains the following
		//   values: 3, 9, 23, 64, 2, 8, 28, 93.
		int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
		Week4Collections.printPoint("1.", "Create an array of int called ages that contains the following\r\n"
				+ "values: 3, 9, 23, 64, 2, 8, 28, 93.", 50);
		System.out.println("\tAges: " + Arrays.toString(ages));
		
		//	a. Programmatically subtract the value of the first element in the array 
		//     from the value in the last element of the array (i.e. do not use ages[7] in your code). 
		//     Print the result to the console.  
		System.out.println("\t1.a - Subtract first element from last element.");
		System.out.println("\t-----------------------------------------------");
		System.out.println("\tSubtracted " + ages[0] + " from " + ages[ages.length - 1] + ": " + subtractArray(ages));
		//  b. Create a new array of int called ages2 with 9 elements (ages2 will be longer than the ages array, and have more elements).  
		System.out.println("\t1.b - Create a new int array called ages two with 9 elements");
		System.out.println("\t-----------------------------------------------");
		int[] ages2 = {3, 9, 23, 64, 2, 8, 28, 93, 20};
		System.out.println("\tAges2 = " + Arrays.toString(ages2));
		//  	i. Make sure that there are 9 elements of type int in this new array.  
				System.out.println("\t\t1.b.i - Make sure there are nine elements.");
				System.out.println("\t\t---------------------------------------");
				if(ages2.length == 9) {
					System.out.println("\t\tAges2 = " +Arrays.toString(ages2));
					System.out.println("\t\tThere are 9 items in the list");
				}
		//		ii. Repeat the subtraction from Step 1.a. (Programmatically subtract the value of the first element in the new array ages2 from the last element of ages2).
				printPoint("\t\t1.b.ii", "Repeat the subtraction from Step 1.a (Programmatically subtract the value of the first element in the new array ages 2 from the last element of ages 2", 50);
				System.out.println("\t\tFirst minus last from Ages2 = " + subtractArray(ages2));
		//		iii. Show that using the index values for the elements is dynamic (works for arrays of different lengths).
				showItCanWorkForAllArrays();
		//  c. Use a loop to iterate through the array and calculate the average age. Print the result to the console.
				int sum = 0;
				for(int i = 0; i < ages.length; i++) {
					sum += ages[i];
				}
				double averageAges = (double)sum / (double)ages.length;
				System.out.println("Ages2 average = " + averageAges);
		//2. Create an array of String called names that contains the following values: “Sam”, “Tommy”, “Tim”, “Sally”, “Buck”, “Bob”.
				String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
		//	a. Use a loop to iterate through the array and calculate the average number of letters per name. Print the result to the console.
				int sumOfLetters = 0;
				for(int i = 0; i < names.length; i++) {
					sumOfLetters += names[i].length();
				}
				double avarageLetters = (double)sumOfLetters / names.length;
				System.out.println("Average letter count: " + avarageLetters);
		//	b. Use a loop to iterate through the array again and concatenate all the names together, separated by spaces, and print the result to the console.
				String combinedNames = " ";
				for(int i = 0; i < names.length; i++) {
					combinedNames += names[i] + " ";
				}
				System.out.println("Combined Names:" + combinedNames);
		//3. How do you access the last element of any array?
				String lastElement = names[names.length - 1];
				System.out.println("Last element of names = " + lastElement);
		//4. How do you access the first element of any array?
				System.out.println("First element of names = " + names[0]);
		//5. Create a new array of int called nameLengths. Write a loop to iterate over the previously created names array and add the length of each name to the nameLengths array.
				int[] nameLengths = new int[names.length];
				for(int i = 0; i < names.length; i++) {
					nameLengths[i] = names[i].length();
				}
				System.out.println("Array of lengths = " + Arrays.toString(nameLengths));
		//6. Write a loop to iterate over the nameLengths array and calculate the sum of all the elements in the array. Print the result to the console.
				int lengthSum = 0;
				for(int i = 0; i < nameLengths.length; i++) {
					lengthSum += nameLengths[i];
				}
				System.out.println("Name length sum = " + lengthSum);
				System.out.println("Multiple word = " + multiplyWord("Hello", 3));
	}
	
		//7. Write a method that takes a String, word, and an int, n, as arguments and returns the word concatenated to itself n number of times. (i.e. if I pass in “Hello” and 3, I expect the method to return “HelloHelloHello”).
		public static String multiplyWord(String word, int n) {
			String multiWord = "";
			for(int i = 0; i < n; i++) {
				multiWord += word;
			}
			return multiWord;
		}
		//8. Write a method that takes two Strings, firstName and lastName, and returns a full name (the full name should be the first and the last name as a String separated by a space).
		public static String fullName(String firstName, String lastName) {
			return firstName + " " + lastName;
		}
		//9. Write a method that takes an array of int and returns true if the sum of all the ints in the array is greater than 100.
		public static boolean arrayCount(int[] array) {
			int sum = 0;
			for(int i = 0; i < array.length; i++) {
				sum += array[i];
			}
			
			return (sum > 100);
		}
		//10. Write a method that takes an array of double and returns the average of all the elements in the array.
		public static double arrayAverageDouble(double[] array) {
			// Declare and initialize sum variable.
			double sum = 0;
			
			// Use a for-loop to add elements together.
			for(int i = 0; i < array.length; i++) {
				sum += array[i];
			}
			
			// Find the average of the array.
			double average = sum / array.length;
			
			// Return average.
			return average;
		}
		//11. Write a method that takes two arrays of double and returns true if the average of the elements in the first array is greater than the average of the elements in the second array.
		public static boolean checkArrays(double[] array1, double[] array2) {
			boolean greater = false;
			double average1 = arrayAverageDouble(array1);
			double average2 = arrayAverageDouble(array2);
			
			if(average1 > average2) {
				greater = true;
			}
			
			return greater;
		}
		//12. Write a method called willBuyDrink that takes a boolean isHotOutside, and a double moneyInPocket, and returns true if it is hot outside and if moneyInPocket is greater than 10.50.
		public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
			boolean canBuyDrink = false;
			if(isHotOutside && moneyInPocket > 10.50) {
				canBuyDrink = true;
			}
			return canBuyDrink;
		}
		//13. Create a method of your own that solves a problem. In comments, write what the method does and why you created it.
		/*
		 * Method name - printPoint.
		 * 
		 * return type - void.
		 * 
		 * access modifier - public, static.
		 * 
		 * parameters - [
		 * 		String point - list point (1, A, 2, B, etc);
		 * 		String description - text explaining what the point it.
		 * 		int numDashes - prints numDashes to screen.
		 * ]
		 * */
		public static void printPoint(
				String point, 			// point (1, A, 2, etc.)
				String description, 	// description.
				int numDashes) {		// dashes.
			// print point and description.
			System.out.println(point + " - " + description);
			// for loop to print dashes.
			for(int i = 0; i < numDashes; i++) {
				// print the dashes.
				System.out.print("-");
			}
			// print newline.
			System.out.println();
			
		}
}
