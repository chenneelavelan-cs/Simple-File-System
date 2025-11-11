package FileSystemUsingCommandDP;

public abstract class FileOperation {
    
    private boolean isRedoAction = false;

    abstract boolean execute() throws Exception;
    abstract boolean undo() throws Exception;

    public boolean isRedoAction() {
        return isRedoAction;
    }

    public void markAsRedoAction() {
        isRedoAction = true;
    }
}
