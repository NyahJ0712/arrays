import java.util.Scanner; // Import Scanner class to read input from user

public class Q1_ArrayTraverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner object for input
        int[] arr = new int[5]; // Declare and create an integer array of size 5

        System.out.println("Enter 5 integers:"); // Prompt user to enter numbers
        for (int i = 0; i < arr.length; i++) { // Loop through array indices
            arr[i] = sc.nextInt(); // Read an integer from user and store in array
        }

        System.out.println("Array in forward order:"); // Print message
        for (int i = 0; i < arr.length; i++) { // Loop from start to end
            System.out.print(arr[i] + " "); // Print each element with a space
        }

        System.out.println("\nArray in reverse order:"); // Print message
        for (int i = arr.length - 1; i >= 0; i--) { // Loop from end to start
            System.out.print(arr[i] + " "); // Print each element in reverse
        }

        sc.close(); // Close Scanner to free resources
    }
}