package repository;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvUtil {

    private static Path resolve(String relPath) {
        Path[] candidates = new Path[] {
            Paths.get(relPath),
            Paths.get("..", relPath),
            Paths.get("..", "..", relPath)
        };
        for (Path p : candidates) {
            if (Files.exists(p)) return p.normalize();
        }
        return Paths.get(relPath);
    }

    public static List<String[]> readAll(String relPath) {
        Path path = resolve(relPath);
        List<String[]> rows = new ArrayList<>();
        try {
            if (!Files.exists(path)) {
                System.out.println("Read warning: not found -> " + path.toAbsolutePath());
                return rows;
            }
            for (String line : Files.readAllLines(path)) {
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                rows.add(line.split(",", -1));
            }
        } catch (IOException e) {
            System.out.println("Read error: " + path.toAbsolutePath() + " -> " + e.getMessage());
        }
        return rows;
    }

    public static void writeAll(String relPath, List<String[]> rows) {
        Path path = resolve(relPath);
        try {
            Files.createDirectories(path.getParent());
            try (PrintWriter pw = new PrintWriter(new FileWriter(path.toFile()))) {
                for (String[] r : rows) pw.println(String.join(",", r));
            }
        } catch (IOException e) {
            System.out.println("Write error: " + path.toAbsolutePath() + " -> " + e.getMessage());
        }
    }

    public static void append(String relPath, String[] row) {
        Path path = resolve(relPath);
        try {
            Files.createDirectories(path.getParent());
            try (FileWriter fw = new FileWriter(path.toFile(), true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(String.join(",", row));
            }
        } catch (IOException e) {
            System.out.println("Append error: " + path.toAbsolutePath() + " -> " + e.getMessage());
        }
    }
}
