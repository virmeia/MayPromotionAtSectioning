package com.udj.logic;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class GradeManager {
    
    private static final String GRADE_FILE = "src/main/resources/data/GradesData.txt";
    private static final String DELIMITER = ",";

    public static String[] getStudentGrade(String studentID, String courseCode) {
        if (!Files.exists(Paths.get(GRADE_FILE))) return new String[]{"", "", "", "", "", ""};
        
        try (BufferedReader br = new BufferedReader(new FileReader(GRADE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length >= 7 && data[0].equals(studentID) && data[1].equals(courseCode)) {
                    String teacherID = (data.length > 7) ? data[7] : "N/A";
                    return new String[]{data[2], data[3], data[4], data[5], data[6], teacherID};
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return new String[]{"", "", "", "", "", ""};
    }

    public static List<String[]> getAllGrades() {
        List<String[]> list = new ArrayList<>();
        
        if (!Files.exists(Paths.get(GRADE_FILE))) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(GRADE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                list.add(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return list;
    }
    
    public static boolean saveGrade(String studentID, String courseCode, String prelim, String midterm, String finals, String teacherID) {
        List<String> lines = new ArrayList<>();
        boolean found = false;
        
        String finalGradeStr = "";
        String status = "";

        if (prelim.equalsIgnoreCase("DRP") || midterm.equalsIgnoreCase("DRP") || finals.equalsIgnoreCase("DRP")) {
            prelim = "DRP"; midterm = "DRP"; finals = "DRP";
            status = "Dropped";
            finalGradeStr = "DRP"; 
        } else {
            double p = parseGrade(prelim);
            double m = parseGrade(midterm);
            double f = parseGrade(finals);
            
            if (p == 0 || m == 0 || f == 0) {
                status = "N/A";
                finalGradeStr = ""; 
            } else {
                double finalGrade = (p + m + f) / 3.0;
                finalGradeStr = String.format("%.2f", finalGrade);
                status = (finalGrade <= 3.0 && finalGrade > 0) ? "Passed" : "Failed";
            }
        }

        String record = String.join(DELIMITER, studentID, courseCode, prelim, midterm, finals, finalGradeStr, status, teacherID);

        File file = new File(GRADE_FILE);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(DELIMITER);
                    if (data.length >= 2 && data[0].equals(studentID) && data[1].equals(courseCode)) {
                        lines.add(record); 
                        found = true;
                    } else {
                        lines.add(line); 
                    }
                }
            } catch (IOException e) { return false; }
        }

        if (!found) lines.add(record);

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String l : lines) pw.println(l);
            return true;
        } catch (IOException e) { return false; }
    }

    public static boolean hasDeficiency(String studentID) {
        if (!Files.exists(Paths.get(GRADE_FILE))) return true; 
        boolean hasAtLeastOneRecord = false;
        try (BufferedReader br = new BufferedReader(new FileReader(GRADE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length >= 7 && data[0].equals(studentID)) {
                    hasAtLeastOneRecord = true;
                    String status = data[6].trim(); 
                    if (status.equalsIgnoreCase("Failed") || status.equalsIgnoreCase("Dropped") || status.equalsIgnoreCase("N/A")) {
                        return true; 
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return !hasAtLeastOneRecord; 
    }
    
    public static void deleteGradesByStudent(String studentID) {
        List<String> remainingLines = new ArrayList<>();
        File file = new File(GRADE_FILE);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length > 0 && !data[0].equals(studentID)) remainingLines.add(line);
            }
        } catch (IOException e) {}
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String l : remainingLines) pw.println(l);
        } catch (IOException e) {}
    }

    private static double parseGrade(String g) {
        try { return Double.parseDouble(g); } catch (Exception e) { return 0.0; }
    }
    
    public static boolean hasGradesForSemester(String semester) {
        java.util.List<String[]> allGrades = getAllGrades();
        return !allGrades.isEmpty();
    }
}