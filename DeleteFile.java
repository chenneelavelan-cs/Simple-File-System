package FileSystemUsingCommandDP;

public class DeleteFile extends FileOperation {

    private String directoryPath;
    private String fileName;

    DeleteFile(String directoryPath, String fileName) {
        this.directoryPath = directoryPath;
        this.fileName = fileName;
    }
    
    public boolean execute() throws Exception {
        return Utils.deleteFile(directoryPath, fileName);
    }

    public boolean undo() throws Exception {
        return Utils.createFile(directoryPath, fileName);
    }

}