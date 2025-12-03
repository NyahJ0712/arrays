import java.util.Scanner; // Import Scanner

public class Q4_CopyReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create Scanner
        int[] arr = new int[5]; // Original array
        int[] copy = new int[5]; // Array to copy values

        System.out.println("Enter 5 integers:"); // Prompt user
        for (int i = 0; i < arr.length; i++) { // Read input
            arr[i] = sc.nextInt(); // Store in original array
        }

        for (int i = 0; i < arr.length; i++) { // Copy each element manually
            copy[i] = arr[i]; // Assign value to copy array
        }

        for (int i = 0; i < copy.length / 2; i++) { // Loop to reverse copy
            int temp = copy[i]; // Store current element in temp
            copy[i] = copy[copy.length - 1 - i]; // Swap with symmetric element
            copy[copy.length - 1 - i] = temp; // Complete the swap
        }

        System.out.println("Reversed array:"); // Print message
        for (int i = 0; i < copy.length; i++) { // Loop through reversed array
            System.out.print(copy[i] + " "); // Print each element
        }

        sc.close(); // Close Scanner
    }
}
