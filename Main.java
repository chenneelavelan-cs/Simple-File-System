package FileSystemUsingCommandDP;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        // NOTE: This is just a simple Idea i implemented to learn command Design Pattern. 
        // Mainly i wanted to learn a design pattern for implementing Undo/Redo functionality.
        // keep in mind, this has a few bugs. 
        // but i learned what i wanted to learn and i am happy with it.

        FilesManager fileManager = FilesManager.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nCurrent Working Directory: " + fileManager.getCurrentWorkingDirectory() + "\n");
            System.out.println("Select an operation:");
            System.out.println("1. Create File");
            System.out.println("2. Delete File");
            System.out.println("3. Create Folder");
            System.out.println("4. Delete Folder");
            System.out.println("5. Change Directory");
            System.out.println("6. Undo Operation");
            System.out.println("7. Redo Operation");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter File name to Create: ");
                    String fileName = scanner.nextLine();
                    System.out.println("\nTrying to Create File With Name: " + fileName + "\n");
                    boolean creationResult = fileManager.createFile(fileName);
                    Utils.logAccordingToResult(creationResult);
                    break;
                case "2":
                    System.out.print("Enter File name to Delete: ");
                    String fileNameToDelete = scanner.nextLine();
                    System.out.println("\nTrying to Delete File With Name: " + fileNameToDelete + "\n");
                    boolean deletionResult = fileManager.deleteFile(fileNameToDelete);
                    Utils.logAccordingToResult(deletionResult);
                    break;
                case "3":
                    System.out.print("Enter Folder name to Create: ");
                    String folderName = scanner.nextLine();
                    System.out.println("\nTrying to Create Folder With Name: " + folderName + "\n");
                    boolean folderCreationResult = fileManager.createFolder(folderName);
                    Utils.logAccordingToResult(folderCreationResult);
                    break;
                case "4":
                    System.out.print("Enter Folder name to Delete: ");
                    String folderNameToDelete = scanner.nextLine();
                    System.out.println("\nTrying to Delete Folder With Name: " + folderNameToDelete + "\n");
                    boolean folderDeletionResult = fileManager.deleteFolder(folderNameToDelete);
                    Utils.logAccordingToResult(folderDeletionResult);
                    break;
                
                case "5":
                    System.out.println("Available Directories:");
                    String currentDirectory = fileManager.getCurrentWorkingDirectory();
                    System.out.println("Current Directory: " + currentDirectory);
                    // get folders in the current path
                    Path currentPath = Paths.get(currentDirectory);
                    try (DirectoryStream<Path> stream = Files.newDirectoryStream(currentPath)) {
                        // list all the available directories in the current path and then ask for input
                        for (Path entry : stream) {
                            if (Files.isDirectory(entry)) {
                                System.out.println(" - " + entry.getFileName());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    System.out.print("Enter Directory path to change to: ");
                    String newDirectoryPath = scanner.nextLine();
                    System.out.println("\nTrying to Change Directory to: " + newDirectoryPath + "\n");
                    boolean changeDirResult = fileManager.changeCurrentDirectory(newDirectoryPath);
                    Utils.logAccordingToResult(changeDirResult);
                    break;
                case "6":
                    System.out.println("\nTrying to undo.\n");
                    boolean undoResult = fileManager.undoFileOperation();
                    Utils.logAccordingToResult(undoResult);
                    break;
                case "7":
                    System.out.println("Trying to redo.\n");
                    boolean redoResult = fileManager.redoFileOperation();
                    Utils.logAccordingToResult(redoResult);
                    break;
                case "8":
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
 