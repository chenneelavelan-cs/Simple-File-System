package FileSystemUsingCommandDP;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Utils {

    public static String directoryPrefix = "FileSystemUsingCommandDP/Playground/";
    
    private Utils() {}

    public static boolean doesFolderExistWithName(String directoryPath, String name) {
        File folder = new File(directoryPrefix + directoryPath + name);

        if (folder.exists() && folder.isDirectory()) {
            return true;
        }

        return false;
    }

    public static boolean doesFolderExistWithName(String name) {
        return Utils.doesFolderExistWithName("", name);
    }

    public static boolean doesFileExistWithName(String directoryPath, String name) {
        File folder = new File(directoryPrefix + directoryPath + name);

        if (folder.exists() && folder.isFile()) {
            return true;
        }

        return false;
    }

    public static boolean createFile(String directoryPath, String name) {
        Path dirPath = Paths.get(directoryPrefix + directoryPath);
        Path filePath = dirPath.resolve(name);

        try {
            // Ensure directory exists
            if (Files.notExists(dirPath)) {
                Files.createDirectories(dirPath); // Creates nested dirs if needed
            }

            // Check if file already exists
            if (Files.exists(filePath)) {
                return false;
            }

            // Create the file
            Files.createFile(filePath);
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public static boolean deleteFile(String directoryPath, String name) {
        Path filePath = Paths.get(directoryPrefix + directoryPath, name);

        try {
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                return true;
            } else {
                return false;
            }
        } catch (IOException e) {
            return false;
        }
    }

    public static boolean createFolder(String directoryPath, String name) {
        Path folderPath = Paths.get(directoryPrefix + directoryPath, name);

        try {
            if (Files.exists(folderPath)) {
                return false;
            } else {
                Files.createDirectories(folderPath);
                return true;
            }
        } catch (IOException e) {
            return false;
        }
    }

    public static boolean deleteFolder(String directoryPath, String name) {
        Path folderPath = Paths.get(directoryPrefix + directoryPath, name);

        try {
            if (Files.exists(folderPath)) {
                Files.delete(folderPath);
                return true;
            } else {
                return false;
            }
        } catch (IOException e) {
            return false;
        }
    }

    public static void logAccordingToResult(boolean result) {
        System.out.println(result ? " Operation Successful!" : "Operation Failed!");
    }

}
