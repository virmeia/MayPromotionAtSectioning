package com.udj.logic;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StudentLoadManager {
    
    private static final String LOAD_FILE = "src/main/resources/data/StudentLoads.txt";
    private static final String DELIMITER = "\\|";
    private static final String WRITE_SEP = "|";

    public static boolean addStudentLoad(String studentID, String code, String section, String day, String start, String end) {
        Path path = Paths.get(LOAD_FILE);
        if (!Files.exists(path)) {
            try { Files.createDirectories(path.getParent()); Files.createFile(path); } catch (IOException e) { return false; }
        }

        String record = String.join(WRITE_SEP, studentID, code, section, day, start, end);
        
        try (PrintWriter pw = new PrintWriter(new FileWriter(LOAD_FILE, true))) {
            pw.println(record);
            return true;
        } catch (IOException e) { return false; }
    }

    public static List<String[]> getStudentLoad(String studentID) {
        List<String[]> loads = new ArrayList<>();
        if (!Files.exists(Paths.get(LOAD_FILE))) return loads;

        try (BufferedReader br = new BufferedReader(new FileReader(LOAD_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length >= 6 && data[0].equalsIgnoreCase(studentID)) {
                    loads.add(data);
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return loads;
    }
    
    public static List<String> getIrregularsInSection(String section, String subjectCode) {
        List<String> irregularIDs = new ArrayList<>();
        Path path = Paths.get(LOAD_FILE);
        
        if (!Files.exists(path)) return irregularIDs;

        try (BufferedReader br = new BufferedReader(new FileReader(LOAD_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length >= 3) {
                    String savedCode = data[1].trim();
                    String savedSection = data[2].trim();
                    
                    if (savedSection.equalsIgnoreCase(section) && savedCode.equalsIgnoreCase(subjectCode)) {
                        irregularIDs.add(data[0]); 
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return irregularIDs;
    }
}