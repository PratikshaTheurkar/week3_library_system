package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String BOOK_FILE = "data/books.txt";
    private static final String MEMBER_FILE = "data/members.txt";

    public void saveBooks(List<Book> books) {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(BOOK_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    public List<Book> loadBooks() {
        File file = new File(BOOK_FILE);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(file))) {
            return (List<Book>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveMembers(List<Member> members) {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(MEMBER_FILE))) {
            oos.writeObject(members);
        } catch (IOException e) {
            System.out.println("Error saving members.");
        }
    }

    public List<Member> loadMembers() {
        File file = new File(MEMBER_FILE);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(file))) {
            return (List<Member>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
