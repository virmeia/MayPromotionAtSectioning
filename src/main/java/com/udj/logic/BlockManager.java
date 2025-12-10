package com.udj.logic;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class BlockManager {

    private static final String BLOCK_FILE = "src/main/resources/data/Blocks.txt";
    private static final String STUDENT_FILE = "src/main/resources/data/StudentsData.txt"; 
    private static final String DELIMITER = ",";
    private static final int MAX_CAPACITY = 30; 
    private static final char MAX_SECTION = 'C'; 

    public static List<String[]> getAllBlocks() {
        List<String[]> list = new ArrayList<>();
        Path path = Paths.get(BLOCK_FILE);

        if (!Files.exists(path)) {
            try { 
                Files.createDirectories(path.getParent()); 
                Files.createFile(path); 
            } catch (IOException e) { return list; }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] data = line.split(DELIMITER);
                    if (data.length >= 4) {
                        list.add(data);
                    }
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static boolean addBlock(String program, String yearLevel, String sectionLetter, String semester) {
        String yearNum = getYearNumber(yearLevel);
        
        String programCode = StudentManager.getProgramCode(program);
        if (program.length() <= 10) programCode = program;

        String blockName = programCode + "-" + yearNum + sectionLetter.toUpperCase();

        if (isBlockExists(blockName, semester)) return false;

        String record = blockName + DELIMITER + programCode + DELIMITER + yearLevel + DELIMITER + semester;

        try (PrintWriter pw = new PrintWriter(new FileWriter(BLOCK_FILE, true))) {
            pw.println(record);
            return true;
        } catch (IOException e) { return false; }
    }

    public static String getOrGenerateAvailableBlock(String program, String yearLevel, String semester) {
        String programCode = StudentManager.getProgramCode(program);
        if (program.length() <= 10) programCode = program;
        
        String yearNum = getYearNumber(yearLevel); 
        char sectionChar = 'A';
        
        while (sectionChar <= MAX_SECTION) { 
            String candidateBlock = programCode + "-" + yearNum + sectionChar;
            
            if (!isBlockExists(candidateBlock, semester)) {
                addBlock(programCode, yearLevel, String.valueOf(sectionChar), semester);
                return candidateBlock;
            }
            
            int currentCount = getStudentCountInBlock(candidateBlock);
            if (currentCount < MAX_CAPACITY) {
                return candidateBlock; 
            }
            
            sectionChar++;
        }
        return "FULL"; 
    }

    public static String promoteBlock(String currentBlock, String nextBlock, String nextYearLevel) {
        List<String[]> allStudents = StudentManager.getAllStudents();
        List<String[]> updatedStudents = new ArrayList<>();
        
        int promotedCount = 0;
        int irregularCount = 0;

        for (String[] student : allStudents) {
            if (student.length > 9) {
                String id = student[0];
                String studentBlock = student[9].trim();

                if (studentBlock.equalsIgnoreCase(currentBlock)) {
                    boolean hasDeficiency = GradeManager.hasDeficiency(id);
                    
                    if (!hasDeficiency) {
                        student[9] = nextBlock;       
                        student[5] = nextYearLevel;   
                        student[6] = "Regular";       
                        promotedCount++;
                    } else {
                        student[9] = nextBlock;          
                        student[5] = nextYearLevel;      
                        student[6] = "Irregular";    
                        irregularCount++;
                    }
                }
            }
            updatedStudents.add(student);
        }

        if (promotedCount == 0 && irregularCount == 0) {
            return "No students found in block " + currentBlock;
        }

        return savePromotedData(updatedStudents) ? 
               "Promotion Complete!\nRegular (Promoted): " + promotedCount + "\nIrregular (Moved Up): " + irregularCount :
               "Error saving promotion data.";
    }

    public static String promoteAllBlocks() {
        String currentSem = com.udj.logic.SystemConfigManager.getSemester();
        boolean isFirstSem = currentSem.startsWith("1st");
        
        List<String[]> allStudents = StudentManager.getAllStudents();
        List<String[]> updatedStudents = new ArrayList<>();
        
        int promotedCount = 0;
        int irregCount = 0;
        int gradCount = 0;
        
        Set<String> blocksToCreate = new HashSet<>();

        for (String[] s : allStudents) {
            if (s.length <= 9) { updatedStudents.add(s); continue; }
            
            String id = s[0];
            String yearLevel = s[5];
            String status = s[6];
            String block = s[9].trim();
            
            if (block.equalsIgnoreCase("N/A") || 
                status.equalsIgnoreCase("Graduated") || status.equalsIgnoreCase("Dropped")) {
                updatedStudents.add(s);
                continue;
            }

            boolean hasDeficiency = GradeManager.hasDeficiency(id);
            
            if (isFirstSem) {
                blocksToCreate.add(block + "|" + s[2] + "|" + yearLevel + "|2nd Semester");
                
                if (hasDeficiency) {
                    s[6] = "Irregular"; 
                    irregCount++;
                } else {
                    promotedCount++;
                }
            } else {
                String nextYearVal = getNextYearLevel(yearLevel);
                
                if (nextYearVal.equals("Graduated")) {
                    if (!hasDeficiency) {
                         s[6] = "Graduated";
                         s[9] = "N/A";
                         gradCount++;
                    } else {
                        s[6] = "Irregular";
                        irregCount++;
                    }
                } else {
                    String nextBlock = getNextBlockName(block);
                    
                    s[5] = nextYearVal; 
                    s[9] = nextBlock;   
                    
                    if (hasDeficiency) {
                        s[6] = "Irregular"; 
                        irregCount++;
                    } else {
                        s[6] = "Regular";   
                        promotedCount++;
                    }
                    
                    blocksToCreate.add(nextBlock + "|" + s[2] + "|" + nextYearVal + "|1st Semester");
                }
            }
            updatedStudents.add(s);
        }
        
        for (String meta : blocksToCreate) {
            String[] p = meta.split("\\|"); 
            if (p.length >= 4 && !isBlockExists(p[0], p[3])) {
                String sectionLetter = p[0].substring(p[0].length() - 1);
                addBlock(p[1], p[2], sectionLetter, p[3]);
            }
        }

        if (savePromotedData(updatedStudents)) {
            return String.format("Batch Processing Complete!\n\nRegular (Promoted): %d\nIrregular (Moved Up): %d\nGraduated: %d", 
                promotedCount, irregCount, gradCount);
        } else {
            return "Error saving student data.";
        }
    }
    
    private static String getNextBlockName(String current) {
        if (current.contains("1")) return current.replace("1", "2");
        if (current.contains("2")) return current.replace("2", "3");
        if (current.contains("3")) return current.replace("3", "4");
        return current; 
    }

    private static String getNextYearLevel(String current) {
        if (current.equalsIgnoreCase("First Year")) return "Second Year";
        if (current.equalsIgnoreCase("Second Year")) return "Third Year";
        if (current.equalsIgnoreCase("Third Year")) return "Fourth Year";
        return "Graduated";
    }

    private static boolean savePromotedData(List<String[]> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
            for (String[] s : students) {
                bw.write(String.join("|", s)); 
                bw.newLine();
            }
            return true;
        } catch (IOException e) { return false; }
    }

    public static boolean deleteBlock(String blockName) {
        List<String[]> allBlocks = getAllBlocks();
        boolean found = false;
        
        try (PrintWriter pw = new PrintWriter(new FileWriter(BLOCK_FILE))) {
            for (String[] block : allBlocks) {
                if (!block[0].equalsIgnoreCase(blockName)) {
                    pw.println(String.join(DELIMITER, block));
                } else {
                    found = true;
                }
            }
        } catch (IOException e) { return false; }
        return found;
    }

    public static boolean isBlockExists(String blockName, String semester) {
        List<String[]> blocks = getAllBlocks();
        for (String[] b : blocks) {
            if (b[0].equalsIgnoreCase(blockName) && b[3].equalsIgnoreCase(semester)) return true;
        }
        return false;
    }

    private static int getStudentCountInBlock(String blockName) {
        int count = 0;
        List<String[]> students = StudentManager.getAllStudents();
        for (String[] s : students) {
            if (s.length > 9 && s[9].trim().equalsIgnoreCase(blockName)) {
                count++;
            }
        }
        return count;
    }

    private static String getYearNumber(String yearLevel) {
        return switch (yearLevel) {
            case "First Year" -> "1";
            case "Second Year" -> "2";
            case "Third Year" -> "3";
            case "Fourth Year" -> "4";
            default -> "1";
        };
    }
}