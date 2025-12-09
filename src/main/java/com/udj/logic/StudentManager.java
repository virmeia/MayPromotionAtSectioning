package com.udj.logic;

import java.io.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class StudentManager {

    private static final String STUDENT_FILE = "src/main/resources/data/StudentsData.txt";
    private static final String DELIMITER = "\\|";
    private static final String SEPARATOR = "|";  

    public static String generateStudentID(String yearLevel) {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
    
        int entryYear = currentYear;
        
        if (yearLevel != null) {
            switch (yearLevel) {
                case "Second Year" -> entryYear = currentYear - 1;
                case "Third Year"  -> entryYear = currentYear - 2;
                case "Fourth Year" -> entryYear = currentYear - 3;
                default -> entryYear = currentYear;
            }
        }

        String yearPrefix = String.valueOf(entryYear).substring(2); 
        String idPrefix = "UDJ-" + yearPrefix + "-"; 

        int nextNumber = 1;

        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                
                if (parts.length > 0 && parts[0].startsWith(idPrefix)) {
                    String[] idParts = parts[0].split("-"); 
                    if (idParts.length >= 3) {
                        try {
                            int num = Integer.parseInt(idParts[2]);
                            if (num >= nextNumber) {
                                nextNumber = num + 1;
                            }
                        } catch (NumberFormatException e) {}
                    }
                }
            }
        } catch (Exception e) {}

        String numberFormatted = String.format("%04d", nextNumber);
        return idPrefix + numberFormatted;
    }

    public static boolean studentIDExists(String id) {
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(id + SEPARATOR)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean saveStudent(String id, String name, String program,
                                      String department, String college, String yearLevel,
                                      String status, String email, String city, String block) {
        try {
            File file = new File(STUDENT_FILE);
            if (!file.getParentFile().exists()) file.getParentFile().mkdirs();

            BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
            
            bw.write(id + SEPARATOR + name + SEPARATOR + program + SEPARATOR + department + SEPARATOR +
                     college + SEPARATOR + yearLevel + SEPARATOR + status + SEPARATOR + email + SEPARATOR + 
                     city + SEPARATOR + block);
            
            bw.newLine();
            bw.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static List<String[]> getAllStudents() {
        List<String[]> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(DELIMITER);
                
                if (data.length >= 10) {
                    students.add(data);
                } 
                else if (data.length == 9) {
                    String[] fixedData = new String[10];
                    System.arraycopy(data, 0, fixedData, 0, 9);
                    fixedData[9] = "N/A"; 
                    students.add(fixedData);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }
    
    public static String[] getStudent(String id) {
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length > 0 && data[0].equals(id)) {
                    if (data.length == 9) {
                        String[] fixedData = new String[10];
                        System.arraycopy(data, 0, fixedData, 0, 9);
                        fixedData[9] = "N/A";
                        return fixedData;
                    }
                    return data;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static String getStudentBlock(String id) {
        String[] student = getStudent(id);
        if (student != null && student.length >= 10) {
            return student[9];
        }
        return null;
    }
    
    public static String getProgramCode(String fullName) {
        if (fullName == null) return "UNK";
        return switch (fullName.trim()) {
            case "Bachelor of Science in Information Technology" -> "BSIT";
            case "Bachelor of Science in Computer Science" -> "BSCS";
            case "Bachelor of Science in Information System" -> "BSIS";
            case "Bachelor of Science in Environmental Science" -> "BSES";
            case "Bachelor of Applied Science in Laboratory Technology" -> "BASLT";
            case "Bachelor of Science in Civil Engineering" -> "BSCE";
            case "Bachelor of Science in Electrical Engineering" -> "BSEE";
            case "Bachelor of Science in Electronics Engineering" -> "BSECE";
            case "Bachelor of Science in Mechanical Engineering" -> "BSME";
            case "Bachelor of Science in Entrepreneurship Management" -> "BSEntrep";
            case "Bachelor of Science in Hospitality Management" -> "BSHM";
            default -> "GEN";
        };
    }
     
    public static String[] getDeptAndCollegeInfo(String programName) {
        String dept = "General";
        String college = "General";

        if (programName == null) return new String[]{dept, college};

        String p = programName.trim();

        switch (p) {
            case "Bachelor of Science in Information Technology", "Bachelor of Science in Computer Science", "Bachelor of Science in Information System" -> {
                dept = "Computer Studies Department";
                college = "College of Science";
            }
            case "Bachelor of Science in Environmental Science", "Bachelor of Applied Science in Laboratory Technology" -> {
                dept = "Chemistry Department";
                college = "College of Science";
            }
            case "Bachelor of Science in Civil Engineering", "Bachelor of Science in Electrical Engineering", "Bachelor of Science in Electronics Engineering", "Bachelor of Science in Mechanical Engineering" -> {
                dept = "Engineering Department";
                college = "College of Engineering";
            }
            case "Bachelor of Science in Entrepreneurship Management", "Bachelor of Science in Hospitality Management" -> {
                dept = "Management Department";
                college = "College of Liberal Arts";
            }
        }

        return new String[]{dept, college};
    } 
    
    public static boolean updateStudent(String originalId, String newName, String program,
                                      String department, String college, String yearLevel,
                                      String status, String email, String city, String block) {
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                
                if (data.length > 0 && data[0].equals(originalId)) {
                    String newLine = originalId + SEPARATOR + newName + SEPARATOR + program + SEPARATOR + department + SEPARATOR +
                                     college + SEPARATOR + yearLevel + SEPARATOR + status + SEPARATOR + email + SEPARATOR + 
                                     city + SEPARATOR + block;
                    lines.add(newLine);
                    found = true;
                } else {
                    lines.add(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        if (!found) return false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean updateStudentBlock(String studentID, String newBlock) {
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                
                if (data.length > 0 && data[0].equals(studentID)) {
                    if (data.length > 9) {
                        data[9] = newBlock;
                        
                        if (newBlock.equalsIgnoreCase("N/A")) {
                            data[6] = "Irregular";
                        }
                        
                        lines.add(String.join(SEPARATOR, data));
                        found = true;
                    } else {
                        lines.add(line);
                    }
                } else {
                    lines.add(line);
                }
            }
        } catch (Exception e) { return false; }

        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
                for (String l : lines) {
                    bw.write(l);
                    bw.newLine();
                }
                return true;
            } catch (Exception e) { return false; }
        }
        return false;
    }

    public static boolean deleteStudent(String id) {
        AccountManager.deleteAccount(id);             
        GradeManager.deleteGradesByStudent(id);      
        EvaluationManager.deleteStudentTracker(id);  
        
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                
                if (data.length > 0 && data[0].trim().equals(id.trim())) {
                    found = true; 
                } else {
                    lines.add(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
                for (String line : lines) {
                    bw.write(line);
                    bw.newLine();
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }
    
    public static boolean promoteBlock(String currentBlock, String nextBlock, String nextYearLevel) {
        List<String[]> allStudents = getAllStudents();
        List<String[]> updatedStudents = new ArrayList<>();
        boolean changed = false;

        for (String[] student : allStudents) {
            if (student.length > 9) {
                String studentBlock = student[9].trim();

                if (studentBlock.equalsIgnoreCase(currentBlock)) {
                    student[9] = nextBlock;     
                    student[5] = nextYearLevel; 
                    changed = true;
                }
            }
            updatedStudents.add(student);
        }

        if (!changed) return false; 

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
            for (String[] s : updatedStudents) {
                bw.write(String.join("|", s)); 
                bw.newLine();
            }
            return true;
        } catch (IOException e) { 
            e.printStackTrace();
            return false; 
        }
    }
    
}