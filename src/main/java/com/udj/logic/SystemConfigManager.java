package com.udj.logic;

import java.io.*;
import java.util.Properties;

public class SystemConfigManager {
    
    private static final String CONFIG_FILE = "src/main/resources/data/config.properties";
    
    public static String getSemester() {
        Properties props = new Properties();
        File file = new File(CONFIG_FILE);
        
        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                props.load(in);
                return props.getProperty("current_semester", "1st Semester");
            } catch (IOException e) {}
        }
        return "1st Semester"; 
    }

    public static void setSemester(String semester) {
        Properties props = new Properties();
        props.setProperty("current_semester", semester);
        
        try {
            File file = new File(CONFIG_FILE);
            if (!file.getParentFile().exists()) file.getParentFile().mkdirs();
            try (FileOutputStream out = new FileOutputStream(file)) {
                props.store(out, "System Configuration");
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}