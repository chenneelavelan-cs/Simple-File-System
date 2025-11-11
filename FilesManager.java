package FileSystemUsingCommandDP;

import java.nio.file.NoSuchFileException;

public class FilesManager {
    
    private String currentWorkingDirectory;
    private static FilesManager instance = null;

    private FilesManager(String currentWorkingDirectory) {
        this.currentWorkingDirectory = currentWorkingDirectory;
    }

    public static FilesManager getInstance(String currentWorkingDirectory) throws NoSuchFileException {

        if (instance == null) {        
            boolean folderAlreadyExists = Utils.doesFolderExistWithName(currentWorkingDirectory);
            if (!folderAlreadyExists) {
                throw new NoSuchFileException(currentWorkingDirectory);
            }
           instance = new FilesManager(currentWorkingDirectory);
        }

        return instance;
    }

    public static FilesManager getInstance() {
        if (instance == null) {
            instance = new FilesManager("");
        }
        return instance;
    }

    public String getCurrentWorkingDirectory() {
        return Utils.directoryPrefix + currentWorkingDirectory;
    }

    public boolean setCurrentWorkingDirectory(String newDirectory) {
        boolean folderAlreadyExists = Utils.doesFolderExistWithName(newDirectory);
        if (folderAlreadyExists) {
            this.currentWorkingDirectory = newDirectory + "/";
            return true;
        }
        return false;
    }

    public boolean createFileInCurrentDirectory(String fileName) {
        return false;
    }

    public boolean deleteFileInCurrentDirectory(String fileName) {
        return false;
    }

    public boolean createFile(String fileName) {
        FileOperation createFileAction = new CreateFile(this.currentWorkingDirectory, fileName);
        try {
            return FileOperationsManager.getInstance().executeFileOperation(createFileAction);
        }
        catch (Exception e) {
            return false;
        }
    }

    public boolean deleteFile(String fileName) {
        FileOperation deleteFileAction = new DeleteFile(this.currentWorkingDirectory, fileName);
        try {
            return FileOperationsManager.getInstance().executeFileOperation(deleteFileAction);
        }
        catch (Exception e) {
            return false;
        }
    }

    public boolean createFolder(String folderName) {
        FileOperation createFolderAction = new CreateFolder(this.currentWorkingDirectory, folderName);
        try {
            return FileOperationsManager.getInstance().executeFileOperation(createFolderAction);
        }
        catch (Exception e) {
            return false;
        }
    }

    public boolean deleteFolder(String folderName) {
        FileOperation deleteFolderAction = new DeleteFolder(this.currentWorkingDirectory, folderName);
        try {
            return FileOperationsManager.getInstance().executeFileOperation(deleteFolderAction);
        }
        catch (Exception e) {
            return false;
        }
    }

    public boolean changeCurrentDirectory(String newDirectory) {
        FileOperation changeDirectoryAction = new ChangeDirectory(this.currentWorkingDirectory, newDirectory);
        try {
            return FileOperationsManager.getInstance().executeFileOperation(changeDirectoryAction);
        }
        catch (Exception e) {
            return false;
        }
    }

    public boolean undoFileOperation() {
        return FileOperationsManager.getInstance().undoFileOperation();
    }

    public boolean redoFileOperation() {
        return FileOperationsManager.getInstance().redoFileOperation();
    }

}
