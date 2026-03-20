package Module11;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> printerQueue = new LinkedList<>();

        System.out.println("=== Simple Printer Queue Simulation ===");
        System.out.println("Enter number of print jobs: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Add jobs to the queue
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name of document " + i + ": ");
            String doc = sc.nextLine();
            printerQueue.add(doc);
        }

        System.out.println("\n--- Printing Documents ---");
        // Process jobs in FIFO order
        while (!printerQueue.isEmpty()) {
            String currentDoc = printerQueue.poll();
            System.out.println("Printing: " + currentDoc);
        }

        System.out.println("\nAll documents have been printed.");
        sc.close();
    }
}
