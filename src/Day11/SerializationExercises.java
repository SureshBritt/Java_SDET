package Day11;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// ---------- Exercise47/48/49: Serializable Student ----------
class Student implements Serializable {
    // ❗ Change this to a different number (e.g., 2L) AFTER writing the file
    // and run the read step again to provoke InvalidClassException (Exercise51).
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private transient String password; // Exercise49: transient -> not serialized
    private transient double grade;    // Exercise49: transient -> not serialized

    public Student(int id, String name, String password, double grade) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public double getGrade() { return grade; }

    @Override
    public String toString() {
        return "Student{id=" + id +
                ", name='" + name + '\'' +
                ", password=" + password +      // will print null after deserialize
                ", grade=" + grade +            // will be 0.0 after deserialize
                '}';
    }
}

public class SerializationExercises {

    // ---- Paths (relative to project root) ----
    private static final String ONE_STUDENT_FILE = "student.ser";
    private static final String MANY_STUDENTS_FILE = "students.ser";

    public static void main(String[] args) {
        try {
            System.out.println("=== Exercise47: Write one Student ===");
            Student s = new Student(101, "Suresh", "secret@123", 92.5);
            writeStudent(s, ONE_STUDENT_FILE);

            System.out.println("\n=== Exercise48: Read same Student ===");
            Student readBack = readStudent(ONE_STUDENT_FILE);
            System.out.println("Deserialized: " + readBack);
            System.out.println("(Note transient fields show as null / 0.0)");

            System.out.println("\n=== Exercise49: Confirm transient ===");
            // Already confirmed by the printed transient fields above.

            System.out.println("\n=== Exercise50: Serialize list of Students ===");
            List<Student> list = new ArrayList<>();
            list.add(new Student(201, "Anita", "pass1", 88.0));
            list.add(new Student(202, "John", "pass2", 76.5));
            list.add(new Student(203, "Maya", "pass3", 91.2));
            writeStudentList(list, MANY_STUDENTS_FILE);
            List<Student> listBack = readStudentList(MANY_STUDENTS_FILE);
            System.out.println("List read back:");
            for (Student st : listBack) System.out.println("  " + st);

            System.out.println("\n=== Exercise51: Handle InvalidClassException ===");
            // How to trigger:
            // 1) Run the program once to create files with serialVersionUID = 1L.
            // 2) Change serialVersionUID in Student to 2L (or any different value).
            // 3) Re-run ONLY the read methods below (or the whole main) to try
            //    reading old files. It will throw InvalidClassException, which we catch.
            tryReadWithVersionMismatch(ONE_STUDENT_FILE);     // try read single
            tryReadListWithVersionMismatch(MANY_STUDENTS_FILE); // try read list

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // ---------- Exercise47 helpers ----------
    private static void writeStudent(Student s, String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(s);
            System.out.println("Wrote Student to: " + path);
        }
    }

    // ---------- Exercise48 helpers ----------
    private static Student readStudent(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (Student) ois.readObject();
        }
    }

    // ---------- Exercise50 helpers ----------
    private static void writeStudentList(List<Student> list, String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(list);
            System.out.println("Wrote Student list to: " + path);
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Student> readStudentList(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (List<Student>) ois.readObject();
        }
    }

    // ---------- Exercise51: Catch version mismatch gracefully ----------
    private static void tryReadWithVersionMismatch(String path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            Object obj = ois.readObject();
            System.out.println("Read OK (no mismatch): " + obj);
        } catch (InvalidClassException ice) {
            System.out.println("⚠ InvalidClassException caught while reading '" + path + "'");
            System.out.println("  serialVersionUID mismatch between saved file and current class.");
            System.out.println("  Fix: revert serialVersionUID or re-serialize with the new version.");
        } catch (Exception e) {
            System.out.println("Other error while reading '" + path + "': " + e);
        }
    }

    private static void tryReadListWithVersionMismatch(String path) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            Object obj = ois.readObject();
            System.out.println("Read OK (no mismatch): " + obj);
        } catch (InvalidClassException ice) {
            System.out.println("⚠ InvalidClassException caught while reading list file '" + path + "'");
            System.out.println("  serialVersionUID mismatch between saved file and current class.");
            System.out.println("  Fix: revert serialVersionUID or re-serialize with the new version.");
        } catch (Exception e) {
            System.out.println("Other error while reading '" + path + "': " + e);
        }
    }
}
