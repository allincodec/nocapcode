package org.allincodec.java.companies.InMemoryFileSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Design an In-Memory File System
 *
 * <h2>Problem Statement</h2>
 * Design a simplified in-memory file system that supports adding a file with a given
 * path and size, deleting a file by path, checking whether a file exists, computing
 * the total size of all stored files, and copying a file from one path to a
 * destination directory (renaming it to the destination path while preserving its
 * size). Files are keyed by their full path in a thread-safe map.
 */
public class InMemoryFileSystem {

    public record File(String filePath, long size) {}

    private final Map<String, File> fileMap;

    public InMemoryFileSystem() {
        fileMap = new ConcurrentHashMap<>();
    }

    private boolean fileNotExists(String filePath) {
        return !fileMap.containsKey(filePath);
    }

    private boolean fileExists(String filePath) {
        return fileMap.containsKey(filePath);
    }

    private boolean addFile(String filePath, long size) {
        if(fileExists(filePath)) return false;

        fileMap.put(filePath, new File(filePath, size));
        return true;
    }

    private boolean deleteFile(String filePath) {
        if(fileNotExists(filePath)) return false;
        fileMap.remove(filePath);
        return true;
    }

    private long getTotalSize() {
        return fileMap.values().stream().mapToLong(File::size).sum();
    }

    public boolean copyFile(String srcPath, String destDir) {
        if (fileNotExists(srcPath)) return false;

        if(destDir == null || destDir.isEmpty()) return false;

        String fileName = srcPath.substring(srcPath.lastIndexOf("/")+1);
        String destPath = destDir + "/" + fileName;

        if (fileMap.containsKey(destPath)) return false;
        File ef = fileMap.get(srcPath);
        fileMap.put(destPath, new File(destPath, ef.size()));
        return true;
    }
}
