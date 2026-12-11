package lab58_60;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Lab58_60 {
    static final String FILE_NAME = "students_records.txt";

    public static void main(String[] args) throws IOException {
        GenericStore<StudentRecord> store = new GenericStore<>();
        store.add(new StudentRecord(101, "Tanish", 92.0));
        store.add(new StudentRecord(102, "Aarav", 84.5));
        store.add(new StudentRecord(103, "Riya", 89.0));

        // 1. WRITE records to file
        writeToFile(store.getAll());
        System.out.println("1. Written to " + FILE_NAME);

        // 2. READ records from file into ArrayList
        ArrayList<StudentRecord> list = readFromFile();
        System.out.println("\n2. Read from file:");
        for (StudentRecord s : list) {
            System.out.println(s);
        }

        // 3. SEARCH record by ID
        int searchId = 102;
        System.out.println("\n3. Searching for ID " + searchId + ":");
        boolean found = false;
        for (StudentRecord s : list) {
            if (s.id == searchId) {
                System.out.println("Found -> " + s);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student ID not found.");
        }

        // 4. UPDATE record and save back to file
        for (StudentRecord s : list) {
            if (s.id == 102) {
                s.marks = 91.5;
            }
        }
        writeToFile(list);
        System.out.println("\n4. After updating ID 102 marks to 91.5:");
        for (StudentRecord s : readFromFile()) {
            System.out.println(s);
        }
    }

    static void writeToFile(List<StudentRecord> records) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (StudentRecord s : records) {
                bw.write(s.toCSV());
                bw.newLine();
            }
        }
    }

    static ArrayList<StudentRecord> readFromFile() throws IOException {
        ArrayList<StudentRecord> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    list.add(StudentRecord.fromCSV(line));
                }
            }
        }
        return list;
    }
}