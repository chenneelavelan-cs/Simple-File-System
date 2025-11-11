package FileSystemUsingCommandDP;

import java.util.Stack;

public class FileOperationsManager {

    private Stack<FileOperation> undoStack;
    private Stack<FileOperation> redoStack;

    private static FileOperationsManager instance = null;

    private FileOperationsManager() {
        this.undoStack = new Stack<FileOperation>();
        this.redoStack = new Stack<FileOperation>();
    }

    public static FileOperationsManager getInstance() {
        if (instance == null) {
            instance = new FileOperationsManager();
        }

        return instance;
    }

    public boolean executeFileOperation(FileOperation fileOperation) {
        boolean isOperationSuccessfull = false;
        try {
            isOperationSuccessfull = fileOperation.execute();
        }
        catch (Exception e) {
            return false;
        }

        if (isOperationSuccessfull) {
            this.undoStack.push(fileOperation);

            if (redoStack.size() != 0) {
                redoStack.clear();
            }
        }
        return isOperationSuccessfull;
    }

    public boolean undoFileOperation() {
        if (undoStack.size() == 0) {
            System.out.println("No operations to undo.");
            return false;
        }

        FileOperation lastFileOperation = undoStack.pop();
        boolean isOperationSuccessfull = false;
        try {
            isOperationSuccessfull = lastFileOperation.undo();
        }
        catch (Exception e) {
            return false;
        }

        if (isOperationSuccessfull) {
            lastFileOperation.markAsRedoAction();
            redoStack.add(lastFileOperation);
        }
        return isOperationSuccessfull;
        
    }

    public boolean redoFileOperation() {
        if (redoStack.size() == 0) {
            System.out.println("No Operations left to Redo");
            return false;
        }

        FileOperation lastFileOperation = redoStack.pop();
        boolean isOperationSuccessfull = false;
        try {
            isOperationSuccessfull = lastFileOperation.execute();
        }
        catch (Exception e) {
            return false;
        }

        if (isOperationSuccessfull) {
            undoStack.add(lastFileOperation);
        }

        return isOperationSuccessfull;

    }

}
