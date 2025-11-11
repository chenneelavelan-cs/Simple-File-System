package FileSystemUsingCommandDP;

public class ChangeDirectory extends FileOperation {
    
    private String newDirectoryPath;
    private String previousDirectoryPath;

    ChangeDirectory(String previousDirectoryPath, String newDirectoryPath) {
        this.previousDirectoryPath = previousDirectoryPath;
        this.newDirectoryPath = newDirectoryPath;
    }

    public boolean execute() throws Exception {
        return FilesManager.getInstance().setCurrentWorkingDirectory(previousDirectoryPath + newDirectoryPath);
    }

    public boolean undo() throws Exception {
        return FilesManager.getInstance().setCurrentWorkingDirectory(previousDirectoryPath);
    }
    
}
