package com.udj.logic;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ScheduleManager {

    private static final String FILE_PATH = "src/main/resources/data/Schedules.txt"; 
    private static final String COURSE_FILE = "src/main/resources/data/Courses.txt";
    private static final String FACULTY_FILE = "src/main/resources/data/FacultysData.txt";
    
    private static final String DELIMITER = "\\|"; 
    private static final String WRITE_SEP = "|";    
    private static final int MAX_SUBJECTS_PER_BLOCK = 8; 

    public static List<String[]> getAllSchedules() {
        List<String[]> schedules = new ArrayList<>();
        Path path = Paths.get(FILE_PATH);

        if (!Files.exists(path)) {
            try { Files.createDirectories(path.getParent()); Files.createFile(path); } catch (IOException e) { return schedules; }
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] data = line.split(DELIMITER, -1);
                    if (data.length == 7) { 
                        schedules.add(data);
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return schedules;
    }

    private static String getCourseSemester(String courseCode) {
        if (!Files.exists(Paths.get(COURSE_FILE))) return "";
        try (BufferedReader br = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); 
                if (data.length > 5 && data[0].trim().equalsIgnoreCase(courseCode)) {
                    return data[5].trim(); 
                }
            }
        } catch (IOException e) {}
        return ""; 
    }
    
    private static int getCourseYearInt(String courseCode) {
        if (!Files.exists(Paths.get(COURSE_FILE))) return 0;
        try (BufferedReader br = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); 
                if (data.length > 4 && data[0].trim().equalsIgnoreCase(courseCode)) {
                    return switch (data[4].trim()) {
                        case "First Year" -> 1;
                        case "Second Year" -> 2;
                        case "Third Year" -> 3;
                        case "Fourth Year" -> 4;
                        default -> 0; 
                    };
                }
            }
        } catch (IOException e) {}
        return 0; 
    }

    private static String getFacultyDepartment(String instructorName) {
        if (!Files.exists(Paths.get(FACULTY_FILE))) return "";
        try (BufferedReader br = new BufferedReader(new FileReader(FACULTY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|"); 
                if (data.length > 2 && data[1].trim().equalsIgnoreCase(instructorName)) {
                    return data[2].trim(); 
                }
            }
        } catch (IOException e) {}
        return "";
    }

    private static String getCourseDepartment(String courseCode) {
        if (!Files.exists(Paths.get(COURSE_FILE))) return "";
        try (BufferedReader br = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); 
                if (data.length > 3 && data[0].trim().equalsIgnoreCase(courseCode)) {
                    return data[3].trim(); 
                }
            }
        } catch (IOException e) {}
        return "";
    }
    
    public static String checkSubjectTaken(String block, String code) {
        List<String[]> allStudents = StudentManager.getAllStudents();
        boolean blockHasStudents = false;
        
        for (String[] s : allStudents) {
            if (s.length > 9 && s[9].trim().equalsIgnoreCase(block)) {
                blockHasStudents = true;
                String studentID = s[0];
                String[] gradeData = GradeManager.getStudentGrade(studentID, code);
                String status = gradeData[4]; 
                
                if (status.equalsIgnoreCase("Passed")) {
                    return "Redundant: Students in " + block + " have already taken " + code + ".";
                }
            }
        }
        return null;
    }

    public static String checkCurriculumRules(String block, String code, String currentID) {
        String subjectSem = getCourseSemester(code);
        String currentSystemSem = SystemConfigManager.getSemester();
        
        if (!subjectSem.isEmpty() && 
            !subjectSem.equalsIgnoreCase("Any Semester") && 
            !subjectSem.equalsIgnoreCase(currentSystemSem)) {
            
            return "Mismatch: Subject is for " + subjectSem + ", but system is " + currentSystemSem + ".";
        }
        
        int courseYear = getCourseYearInt(code);
        int blockYear = 0;
        
        if (block.contains("-")) {
            String[] parts = block.split("-");
            if (parts.length > 1) {
                String suffix = parts[1]; 
                if (!suffix.isEmpty() && Character.isDigit(suffix.charAt(0))) {
                    blockYear = Character.getNumericValue(suffix.charAt(0));
                }
            }
        }
        
        if (courseYear > 0 && blockYear > 0) {
            if (courseYear < blockYear) {
                 return "Invalid: " + code + " is a Year " + courseYear + " subject. Block is Year " + blockYear + ".";
            }
            if (courseYear > blockYear) {
                return "Invalid: " + code + " is for Year " + courseYear + ". Block " + block + " cannot take it yet.";
            }
        }

        List<String[]> schedules = getAllSchedules();
        for (String[] s : schedules) {
            if (s[0].equals(currentID)) continue;
            if (s[1].equalsIgnoreCase(block) && s[2].equalsIgnoreCase(code)) {
                return "Duplicate: Block " + block + " already has " + code + ".";
            }
        }

        return null; 
    }

    public static String checkDepartmentMatch(String instructor, String courseCode) {
        String facultyDept = getFacultyDepartment(instructor);
        String courseDept = getCourseDepartment(courseCode);

        if (facultyDept.isEmpty() || courseDept.isEmpty() || instructor.equals("TBA")) {
            return null; 
        }

        boolean match = facultyDept.toUpperCase().contains(courseDept.toUpperCase());
        boolean isGenEd = courseDept.equalsIgnoreCase("ALL");

        if (!match && !isGenEd) {
            return "Restriction: " + instructor + " (" + facultyDept + ") cannot teach " + courseDept + ".";
        }
        return null;
    }

    public static String checkConflicts(String block, String day, String start, String end, String instructor, String currentID) {
        List<String[]> schedules = getAllSchedules();
        
        long blockCount = schedules.stream()
                .filter(s -> s[1].equalsIgnoreCase(block) && !s[0].equals(currentID))
                .count();
        if (blockCount >= MAX_SUBJECTS_PER_BLOCK) return "Block Limit Reached (Max 8 Subjects).";

        for (String[] s : schedules) {
            if (s[0].equals(currentID)) continue; 

            if (s[3].equalsIgnoreCase(day)) {
                String existStart = s[4];
                String existEnd = s[5];
                String existInstructorID = s[6];

                boolean isOverlap = (start.compareTo(existEnd) < 0) && (end.compareTo(existStart) > 0);

                if (isOverlap) {
                    if (existInstructorID.equalsIgnoreCase(instructor)) {
                        return "Conflict: Instructor " + instructor + " is booked.";
                    }
                    if (s[1].equalsIgnoreCase(block)) {
                        return "Conflict: Block " + block + " has class.";
                    }
                }
            }
        }
        return null;
    }

    public static boolean addSchedule(String block, String code, String day, String start, String end, String instructor) {
        String deptError = checkDepartmentMatch(instructor, code);
        if (deptError != null) {
            javax.swing.JOptionPane.showMessageDialog(null, deptError, "Restricted", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        String takenError = checkSubjectTaken(block, code);
        if (takenError != null) {
             javax.swing.JOptionPane.showMessageDialog(null, takenError, "Redundant Subject", javax.swing.JOptionPane.WARNING_MESSAGE);
             return false;
        }

        String curricError = checkCurriculumRules(block, code, "NEW");
        if (curricError != null) {
            javax.swing.JOptionPane.showMessageDialog(null, curricError, "Curriculum Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }

        String error = checkConflicts(block, day, start, end, instructor, "NEW");
        if (error != null) {
            javax.swing.JOptionPane.showMessageDialog(null, error, "Conflict", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }

        String id = generateSchedID();
        String newRecord = String.join(WRITE_SEP, id, block, code, day, start, end, instructor);

        return writeLine(newRecord, true);
    }
    
    public static boolean updateSchedule(String id, String block, String code, String day, String start, String end, String instructor) {
        String deptError = checkDepartmentMatch(instructor, code);
        if (deptError != null) {
            javax.swing.JOptionPane.showMessageDialog(null, deptError, "Restricted", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        String takenError = checkSubjectTaken(block, code);
        if (takenError != null) {
             javax.swing.JOptionPane.showMessageDialog(null, takenError, "Redundant Subject", javax.swing.JOptionPane.WARNING_MESSAGE);
             return false;
        }

        String curricError = checkCurriculumRules(block, code, id);
        if (curricError != null) {
            javax.swing.JOptionPane.showMessageDialog(null, curricError, "Curriculum Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }

        String error = checkConflicts(block, day, start, end, instructor, id);
        if (error != null) {
            javax.swing.JOptionPane.showMessageDialog(null, error, "Conflict", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }

        List<String[]> all = getAllSchedules();
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (String[] s : all) {
                if (s[0].equals(id)) {
                    pw.println(String.join(WRITE_SEP, id, block, code, day, start, end, instructor));
                } else {
                    pw.println(String.join(WRITE_SEP, s));
                }
            }
            return true;
        } catch (IOException e) { return false; }
    }

    public static boolean deleteSchedule(String id) {
        List<String[]> all = getAllSchedules();
        boolean found = false;
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (String[] s : all) {
                if (!s[0].equals(id)) {
                    pw.println(String.join(WRITE_SEP, s));
                } else {
                    found = true;
                }
            }
        } catch (IOException e) { return false; }
        return found;
    }

    public static String generateSchedID() {
        List<String[]> schedules = getAllSchedules();
        if (schedules.isEmpty()) return "SCD001";
        
        int maxId = 0;
        for (String[] s : schedules) {
            String id = s[0];
            if (id.startsWith("SCD")) {
                try {
                    int num = Integer.parseInt(id.substring(3)); 
                    if (num > maxId) maxId = num;
                } catch (NumberFormatException ignored) {}
            }
        }
        return String.format("SCD%03d", maxId + 1);
    }

    private static boolean writeLine(String record, boolean append) {
        try {
            File f = new File(FILE_PATH);
            if (!f.getParentFile().exists()) f.getParentFile().mkdirs();
            try (PrintWriter pw = new PrintWriter(new FileWriter(f, append))) {
                pw.println(record);
                return true;
            }
        } catch (IOException e) { return false; }
    }
    
    public static boolean clearAllSchedules() {
        try {
            new PrintWriter(new FileWriter(FILE_PATH, false)).close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean hasSchedulesForSem(String semester) {
        return !getAllSchedules().isEmpty();
    }
}