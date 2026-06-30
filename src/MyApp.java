/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author User
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class MyApp {
    public static void main(String[] args) {
        // Set a security manager
        System.setSecurityManager(new SecurityManager());

        // Perform operations that require security checks
        try {
            // Example: Read a system property (requires permission)
            String javaVersion = System.getProperty("java.version");
            System.out.println("Java Version: " + javaVersion);

            // Example: Access a file (requires permission)
            File file = new File("test.txt");
            FileInputStream fis = new FileInputStream(file);
            fis.close();
            System.out.println("File access granted.");

        } catch (SecurityException | IOException e) {
            System.err.println("Security exception: " + e.getMessage());
        }
    }
}
