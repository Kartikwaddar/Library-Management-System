public class IssueManagement {

    public static void issueBook(String bookName) {
        System.out.println("Book issued successfully: " + bookName);
    }

    public static void main(String[] args) {
        issueBook("Java Programming");
        issueBook("Data Structures");
    }
}