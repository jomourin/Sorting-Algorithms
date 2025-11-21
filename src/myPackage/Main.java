/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package myPackage;

/**
 *
 * @author jom
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // RANDOM ARRAY
        
        int[] random1 = {64, 34, 25, 12, 22, 11, 90};
        int[] random2 = {64, 34, 25, 12, 22, 11, 90};
        int[] random3 = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== RANDOM ARRAY ===");
        System.out.print("Original: ");
        Sorter.printArray(random1);

        System.out.println("\nBubble Sort:");
        Sorter.bubbleSort(random1);
        Sorter.printArray(random1);

        System.out.println("\nInsertion Sort:");
        Sorter.insertionSort(random2);
        Sorter.printArray(random2);

        System.out.println("\nSelection Sort:");
        Sorter.selectionSort(random3);
        Sorter.printArray(random3);

        // NEARLY SORTED ARRAY

        int[] nearly1 = {1, 2, 3, 5, 4, 6, 7};
        int[] nearly2 = {1, 2, 3, 5, 4, 6, 7};
        int[] nearly3 = {1, 2, 3, 5, 4, 6, 7};

        System.out.println("\n=== NEARLY SORTED ARRAY ===");
        System.out.print("Original: ");
        Sorter.printArray(nearly1);

        System.out.println("\nBubble Sort:");
        Sorter.bubbleSort(nearly1);
        Sorter.printArray(nearly1);

        System.out.println("\nInsertion Sort:");
        Sorter.insertionSort(nearly2);
        Sorter.printArray(nearly2);

        System.out.println("\nSelection Sort:");
        Sorter.selectionSort(nearly3);
        Sorter.printArray(nearly3);


        // REVERSED ARRAY

        int[] rev1 = {9, 8, 7, 6, 5, 4, 3};
        int[] rev2 = {9, 8, 7, 6, 5, 4, 3};
        int[] rev3 = {9, 8, 7, 6, 5, 4, 3};

        System.out.println("\n=== REVERSED ARRAY ===");
        System.out.print("Original: ");
        Sorter.printArray(rev1);

        System.out.println("\nBubble Sort:");
        Sorter.bubbleSort(rev1);
        Sorter.printArray(rev1);

        System.out.println("\nInsertion Sort:");
        Sorter.insertionSort(rev2);
        Sorter.printArray(rev2);

        System.out.println("\nSelection Sort:");
        Sorter.selectionSort(rev3);
        Sorter.printArray(rev3);
    }
    
}
