import java.util.Scanner; // Import Scanner class

public class Q3_SearchCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner
        int[] arr = new int[5]; // Declare integer array

        System.out.println("Enter 5 integers:"); // Prompt for input
        for (int i = 0; i < arr.length; i++) { // Loop to read values
            arr[i] = sc.nextInt(); // Store each input in array
        }

        System.out.print("Enter value to search: "); // Ask for search value
        int search = sc.nextInt(); // Read search value
        int count = 0; // Initialize count of occurrences

        for (int i = 0; i < arr.length; i++) { // Loop through array
            if (arr[i] == search) { // Check if element matches search
                count++; // Increment count if match found
            }
        }

        if (count > 0) { // If at least one match found
            System.out.println(search + " exists in the array " + count + " time(s).");
        } else { // No match found
            System.out.println(search + " does not exist in the array.");
        }

        sc.close(); // Close Scanner
    }
}
