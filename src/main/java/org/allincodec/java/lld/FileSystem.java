package org.allincodec.java.lld;

import java.util.*;

public class FileSystem {
     static class Node {
         String content;
         boolean isFile;
         String nodeName;
         Map<String, Node> children = new HashMap<>();
     }

     record Entry(String path, String name, Node node) {}

     private final Node root = new Node();

     public String createDirectory(String path) {
         // directory is simple path if found return path else create directory and return path
         Node curr = root;
         for(String part: path.split("/")) {
            if(part.isEmpty()) continue;
            curr = curr.children.computeIfAbsent(part, k -> new Node());
        }
         return path;
     }

    /**
     * a/b/c/filename.txt
     * /
     *  a->
     *    b->
     *     c->
     */
     public String createFile(String path, String content) {
        String[] parts = path.split("/");
        String fileName = parts[parts.length-1];

        // path created
        Node parent = root;
        for(int i=0; i < parts.length-1; i++) {
            if(parts[i].isEmpty()) continue;
            parent = parent.children.computeIfAbsent(parts[i], k -> new Node());
        }

        // create file if exists update content else create new file
         Node file = parent.children.get(fileName);
        if(file!=null && file.isFile) {
            file.content = content;
        } else {
            Node newFile = new Node();
            newFile.isFile = true;
            newFile.content = content;
            parent.children.put(fileName, newFile);
        }
        return path;
     }

     public List<String> findGlobal(String fileName) {
         Node curr = root;
         List<String> result = new ArrayList<>();

         // search
         Queue<Entry> q = new LinkedList<>();
         q.add(new Entry("", "", curr));

         while (!q.isEmpty()) {
             Entry ent = q.poll();
             Node node = ent.node();
             String name = ent.name();

             if (node != null && node.isFile && name.equals(fileName)) {
                 result.add(ent.path());
             }

             for (Map.Entry<String, Node> entry : node.children.entrySet()) {
                 var nodeName = entry.getKey();
                 var currNode = entry.getValue();
                 q.add(new Entry(ent.path() + "/" + nodeName, nodeName, currNode));
             }
         }

         if (result.isEmpty()) {
             throw new RuntimeException("Unable to find the file: " + fileName);
         }
         return result;
     }

     public List<String> list(String path) {

         Node curr = root;
         String[] parts = path.split("/");
         List<String> result = new ArrayList<>();
         for(int i=0; i < parts.length; i++) {
             if(parts[i].isEmpty()) continue;
             curr = curr.children.get(parts[i]);
             if(curr == null) {
                 throw new RuntimeException("Path not found: " + path);
             }
         }

         for(Map.Entry<String, Node> entry: curr.children.entrySet()) {
             var fileName = entry.getKey();
             var node = entry.getValue();

             if(node.isFile) {
                 result.add("File: " + fileName);
             } else {
                 result.add("Directory: " + fileName);
             }
         }
        return result;
     }

    public static void main(String[] args) {
        FileSystem fileSystem = new FileSystem();
        String dirPath = fileSystem.createDirectory("/a/b/c");
        System.out.println("Directory created: " + dirPath);

        String filePath = fileSystem.createFile("/a/b/c/filename.txt", "Hello, World!");
        System.out.println("File created: " + filePath);

        String filePath1 = fileSystem.createFile("/a/b/d/filename.txt", "Hello, World!");
        System.out.println("File created: " + filePath1);



        System.out.println(fileSystem.findGlobal("filename.txt"));
        System.out.println(fileSystem.list("/a/b"));
    }


}
