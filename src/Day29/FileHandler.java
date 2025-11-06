package Day29;

import java.io.*;
import java.util.List;

public class FileHandler {

    private static final String FILE_PATH = "employees.dat";

    public static void saveToFile(List<Employee> employees) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(employees);
            System.out.println("✅ Employee data saved to file successfully.");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Employee> readFromFile() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<Employee>) ois.readObject();
        }
    }
}
