import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (findBook(book.getId()) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    public void searchBook(int id) {
        Book book = findBook(id);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }

    public void issueBook(int id) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
        } else if (book.isIssued()) {
            System.out.println("Book is already issued!");
        } else {
            book.setIssued(true);
            System.out.println("Book issued successfully!");
        }
    }

    public void returnBook(int id) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
        } else if (!book.isIssued()) {
            System.out.println("Book was not issued!");
        } else {
            book.setIssued(false);
            System.out.println("Book returned successfully!");
        }
    }

    public void removeBook(int id) {
        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
        } else if (book.isIssued()) {
            System.out.println("Return the book before removing it!");
        } else {
            books.remove(book);
            System.out.println("Book removed successfully!");
        }
    }
}
