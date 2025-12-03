import java.util.Scanner; // Import Scanner class

public class Q2_ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner object
        int[] arr = new int[5]; // Declare and create an integer array
        int sum = 0; // Initialize sum to 0
        int max, min; // Declare variables for maximum and minimum

        System.out.println("Enter 5 integers:"); // Prompt user
        for (int i = 0; i < arr.length; i++) { // Loop to read numbers
            arr[i] = sc.nextInt(); // Store input in array
        }

        max = min = arr[0]; // Initialize max and min to first element

        for (int i = 0; i < arr.length; i++) { // Loop through array
            if (arr[i] > max) max = arr[i]; // Update max if current element is larger
            if (arr[i] < min) min = arr[i]; // Update min if current element is smaller
            sum += arr[i]; // Add current element to sum
        }

        double average = (double) sum / arr.length; // Calculate average as double

        System.out.println("Maximum value: " + max); // Print max
        System.out.println("Minimum value: " + min); // Print min
        System.out.println("Sum: " + sum); // Print sum
        System.out.println("Average: " + average); // Print average

        sc.close(); // Close Scanner
    }
}
