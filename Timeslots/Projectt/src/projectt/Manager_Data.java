
package online_appointment;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Manager_Data {

    private static final String FILE_NAME = "DataFile.txt"; // Change to "data" if your file has no extension

    public ArrayList<String> loadAllData() {
        ArrayList<String> records = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("File not found at: " + file.getAbsolutePath());
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                records.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return records;
    }

    public String getAllDataAsText() {
        ArrayList<String> records = loadAllData();
        return String.join(System.lineSeparator(), records);
    }

    public static void main(String[] args) {
        Manager_Data manager = new Manager_Data();
        System.out.println(manager.getAllDataAsText());
    }
}