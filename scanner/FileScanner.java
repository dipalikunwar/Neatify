package scanner;

import java.io.File;
import java.util.*;

public class FileScanner {

    public void scanAndList(String folderPath) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("❌ Invalid folder path.");
            return;
        }

        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("No files found.");
            return;
        }

        System.out.println("Files found:");
        for (File file : files) {
            if (file.isFile()) {
                System.out.println("- " + file.getName() + " (" + file.length() / 1024 + " KB)");
            }
        }
    }

    public void listFilesBySize(String folderPath) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("❌ Invalid folder path.");
            return;
        }

        File[] files = folder.listFiles(File::isFile);
        if (files == null || files.length == 0) {
            System.out.println("No files found.");
            return;
        }

        List<File> fileList = Arrays.asList(files);
        fileList.sort((f1, f2) -> Long.compare(f2.length(), f1.length()));

        System.out.println("Files sorted by size:");
        for (File file : fileList) {
            System.out.println(file.getName() + " – " + file.length() / 1024 + " KB");
        }
    }

    public void listLargeFiles(String folderPath, long sizeThresholdMB) {
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("❌ Invalid folder path.");
            return;
        }

        File[] files = folder.listFiles(File::isFile);
        if (files == null || files.length == 0) {
            System.out.println("No files found.");
            return;
        }

        long thresholdBytes = sizeThresholdMB * 1024 * 1024;
        boolean found = false;

        System.out.println("Files larger than " + sizeThresholdMB + " MB:");
        for (File file : files) {
            if (file.length() > thresholdBytes) {
                System.out.println(file.getName() + " – " + file.length() / (1024 * 1024) + " MB");
                found = true;
            }
        }

        if (!found) {
            System.out.println("✅ No large files found.");
        }
    }
}
