package FileSystemUsingCommandDP;

import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

public class DeleteFolder extends FileOperation {
    private final String directoryPath;
    private final String folderName;

    // Backup: store file relative paths -> file data bytes
    private final Map<Path, byte[]> backupData = new HashMap<>();

    public DeleteFolder(String directoryPath, String folderName) {
        this.directoryPath = directoryPath;
        this.folderName = folderName;
    }

    @Override
    public boolean execute() throws Exception {
        Path folderPath = Paths.get(Utils.directoryPrefix, directoryPath, folderName);

        if (!Files.exists(folderPath) || !Files.isDirectory(folderPath)) {
            System.out.println("Folder not found: " + folderPath);
            return false;
        }

        // Backup all files recursively
        try {
            Files.walk(folderPath)
                    .filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            Path relative = folderPath.relativize(path);
                            backupData.put(relative, Files.readAllBytes(path));
                        } catch (IOException e) {
                            throw new RuntimeException("Backup failed for: " + path, e);
                        }
                    });

            // Delete folder recursively
            Files.walk(folderPath)
                    .sorted((a, b) -> b.compareTo(a)) // delete children first
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            throw new RuntimeException("Failed to delete: " + path, e);
                        }
                    });

            System.out.println("Deleted folder: " + folderPath);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean undo() throws Exception {
        Path folderPath = Paths.get(Utils.directoryPrefix, directoryPath, folderName);

        if (backupData.isEmpty()) {
            System.out.println("No backup found. Cannot undo.");
            return false;
        }

        try {
            Files.createDirectories(folderPath);

            // Restore all files and contents
            for (Map.Entry<Path, byte[]> entry : backupData.entrySet()) {
                Path file = folderPath.resolve(entry.getKey());
                Files.createDirectories(file.getParent());
                Files.write(file, entry.getValue());
            }

            System.out.println("Restored folder: " + folderPath);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
