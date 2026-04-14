import java.io.*;
import java.util.*;

public class NotesApp {

    static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Notes App ---");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addNote(sc);
                    break;

                case 2:
                    viewNotes();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ✍️ Write note to file
    static void addNote(Scanner sc) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true); // append mode
            System.out.print("Enter your note: ");
            String note = sc.nextLine();

            fw.write(note + "\n");
            fw.close();

            System.out.println("Note saved!");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // 📖 Read notes from file
    static void viewNotes() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            System.out.println("\n--- Your Notes ---");

            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }

            br.close();
        } catch (IOException e) {
            System.out.println("No notes found or error reading file.");
        }
    }
}