import java.util.*;

public class Week1CS124{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Algorithm Performance Comparison ===");
        System.out.println("Enter the size of the array (n): ");
        int n = sc.nextInt();
        
        System.out.println("Enter the search key for linear search: ");
        int key = sc.nextInt();
        
        // Create and populate array
        int[] array = new int[n];
        for(int i = 0; i < n; i++){
            array[i] = i + 1;
        }
        
        Week1CS124 algo = new Week1CS124();
        
        // Algorithm A: Linear Search
        System.out.println("\n--- Algorithm A: Linear Search ---");
        long startTimeA = System.nanoTime();
        int resultA = algo.linearSearch(array, key);
        long endTimeA = System.nanoTime();
        long executionTimeA = endTimeA - startTimeA;
        
        System.out.println("Search for key: " + key);
        if(resultA != -1){
            System.out.println("Element found at index: " + resultA);
        } else {
            System.out.println("Element not found");
        }
        System.out.println("Execution Time: " + executionTimeA + " ns");
        System.out.println("Execution Time: " + (executionTimeA / 1000.0) + " ms");
        
        // Algorithm B: Nested Loop
        System.out.println("\n--- Algorithm B: Nested Loop ---");
        long startTimeB = System.nanoTime();
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                count++;
            }
        }
        long endTimeB = System.nanoTime();
        long executionTimeB = endTimeB - startTimeB;
        
        System.out.println("Loop iterations count: " + count);
        System.out.println("Execution Time: " + executionTimeB + " ns");
        System.out.println("Execution Time: " + (executionTimeB / 1000.0) + " ms");
        
        // Comparison Results
        System.out.println("\n=== Comparison Results ===");
        System.out.println("Algorithm A (Linear Search): " + executionTimeA + " ns");
        System.out.println("Algorithm B (Nested Loop): " + executionTimeB + " ns");
        
        long difference = Math.abs(executionTimeA - executionTimeB);
        if(executionTimeA < executionTimeB){
            double ratio = (double) executionTimeB / executionTimeA;
            System.out.println("Algorithm A is faster by " + difference + " ns");
            System.out.println("Algorithm B is " + ratio + "x slower than Algorithm A");
        } else {
            double ratio = (double) executionTimeA / executionTimeB;
            System.out.println("Algorithm B is faster by " + difference + " ns");
            System.out.println("Algorithm A is " + ratio + "x slower than Algorithm B");
        }
        
        sc.close();
    }   

    public int linearSearch(int[] A, int key) {
        for (int i = 0; i < A.length; i++) {
            if (A[i] == key) return i;
        }
        return -1;
    }

}