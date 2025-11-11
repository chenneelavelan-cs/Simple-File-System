package FileSystemUsingCommandDP;
import java.nio.file.FileAlreadyExistsException;

public class CreateFile extends FileOperation {
    
    private String directoryPath;
    private String fileName;

    CreateFile(String directoryPath, String fileName) {
        this.directoryPath = directoryPath;
        this.fileName = fileName;
    }
    
    public boolean execute() throws Exception {
        boolean doesFileAlreadyExistWithName = Utils.doesFileExistWithName(directoryPath, fileName);
        if (doesFileAlreadyExistWithName) {
            throw new FileAlreadyExistsException(fileName);
        }

        return Utils.createFile(directoryPath, fileName);
    }

    public boolean undo() throws Exception {
        return Utils.deleteFile(directoryPath, fileName);
    }
}
