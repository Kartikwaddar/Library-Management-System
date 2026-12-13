public class ReturnManagement {

    public static void returnBook(String bookName) {
        System.out.println("Book returned successfully: " + bookName);
    }

    public static void main(String[] args) {
        returnBook("Java Programming");
        returnBook("Data Structures");
    }
}