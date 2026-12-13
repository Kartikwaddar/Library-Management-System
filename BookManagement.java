import java.util.ArrayList;

public class BookManagement {

    static ArrayList<String> books = new ArrayList<>();

    public static void addBook(String title) {
        books.add(title);
        System.out.println("Book added successfully!");
    }

    public static void displayBooks() {
        System.out.println("Available Books:");

        for (String book : books) {
            System.out.println(book);
        }
    }

    public static void main(String[] args) {
        addBook("Java Programming");
        addBook("Data Structures");

        displayBooks();
    }
}