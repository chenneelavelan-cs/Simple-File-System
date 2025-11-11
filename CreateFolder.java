package FileSystemUsingCommandDP;

public class CreateFolder extends FileOperation {

    private String directoryPath;
    private String folderName;

    CreateFolder(String directoryPath, String folderName) {
        this.directoryPath = directoryPath;
        this.folderName = folderName;
    }
    
    public boolean execute() throws Exception {
        return Utils.createFolder(directoryPath, folderName);
    }

    public boolean undo() throws Exception {
        return Utils.deleteFolder(directoryPath, folderName);
    }
    
}
