import java.io.*;

public class SimpleMedicalLogDisplay {
    
    public static void main(String[] args) {
        File medicalLogFile;
        medicalLogFile = new File("jdbc:ucanaccess:\"C:\\Users\\HP\\OneDrive\\Desktop\\medicalLogFile.txt.docx\"");
        
        try {
            // Create FileReader to read the file
            FileReader fileReader = new FileReader("jdbc:ucanaccess:\"C:\\Users\\HP\\OneDrive\\Desktop\\medicalLogFile.txt.docx\"");
            try (BufferedReader reader = new BufferedReader(fileReader)) {
                System.out.println("Medical Log Contents:");
                System.out.println("=====================");
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);  // Display each line on screen
                }
                // Close the reader
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: Cannot find medical log file!");
            System.out.println("Make sure 'medicalLogFile.txt.docx' exists in the current directory.");
            
        } catch (IOException e) {
            System.out.println("Error: Cannot read medical log file!");
            System.out.println("The file might be corrupted or inaccessible.");
        }
    }
}