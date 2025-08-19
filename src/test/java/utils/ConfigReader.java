package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    static {
        try{
        // Load the properties file
        String filePath = "/Users/yusufcanturan/Desktop/saucedemo2/configuration.properties";
        FileInputStream fileInputStream = new FileInputStream(filePath);
        properties = new Properties();
        properties.load(fileInputStream);
        fileInputStream.close();
        }catch (IOException exception){
            exception.printStackTrace();
            System.out.println("FAILED TO LOAD CONFIGURATION PROPERTIES");
        }
    }

    // Let's create a reader method to read the fields
    public static String getProperty(String key){
        return properties.getProperty(key);
    }




}
