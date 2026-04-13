package Brushup;
public class Library {

    static int bookId = 101;
    static String bookTitle = "Java Programming";
    static boolean isAvailable = true;

    public static void main(String[] args) {

        showBookDetails();
        issueBook();
        showBookDetails();
        returnBook();
        showBookDetails();
    }

    // Display book details
    public static void showBookDetails() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Book Title: " + bookTitle);

        switch (isAvailable ? 1 : 0) {
            case 1:
                System.out.println("Status: Available");
                break;
            case 0:
                System.out.println("Status: Issued");
                break;
        }
    }

    // Issue book
    public static void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("\nBook issued successfully.");
        } else {
            System.out.println("\nBook is already issued.");
        }
    }

    // Return book
    public static void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("\nBook returned successfully.");
        } else {
            System.out.println("\nBook is already available.");
        }
    }
}
