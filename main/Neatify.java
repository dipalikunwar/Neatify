package main;

import scanner.FileScanner;
import java.util.Scanner;

public class Neatify {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileScanner fileScanner = new FileScanner();

        System.out.println("🧼 Welcome to Neatify – Smart Digital Decluttering Assistant");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Scan folder and list files");
            System.out.println("2. List files by size (descending)");
            System.out.println("3. List large files (>X MB)");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter folder path to scan: ");
                    String folderPath = scanner.nextLine();
                    fileScanner.scanAndList(folderPath);
                    break;

                case 2:
                    System.out.print("Enter folder path to scan: ");
                    String sizePath = scanner.nextLine();
                    fileScanner.listFilesBySize(sizePath);
                    break;

                case 3:
                    System.out.print("Enter folder path: ");
                    String largePath = scanner.nextLine();
                    System.out.print("Enter size threshold in MB (e.g., 100): ");
                    long threshold = scanner.nextLong();
                    scanner.nextLine();  // clear buffer
                    fileScanner.listLargeFiles(largePath, threshold);
                    break;

                case 4:
                    System.out.println("Goodbye! Stay tidy. ✨");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
