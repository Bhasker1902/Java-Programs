class LibraryItem {
    int id;
    String title;
    int year;
    static int count = 0;
    LibraryItem() {
        id = 0;
        title = "Not Updated";
        year = 0;
        count++;
    }
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
    double lateFee(int days) {
        return 0;
    }
}
class Book extends LibraryItem {
    String author;
    int pages;
    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }
    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }
    Book(Book obj) {
        this(obj.id, obj.title, obj.year,
             obj.author, obj.pages);
    }
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
    double lateFee(int days) {
        return days * 2;
    }
}
class ReferenceBook extends Book {
    int edition;
    boolean restricted;
    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + restricted);
    }
    boolean canBorrow() {
        return !restricted;
    }
    double lateFee(int days) {
        return 0;
    }
}
class Magazine extends LibraryItem {
    int issue;
    String publisher;
    Magazine(int id, String title, int year,
             int issue, String publisher) {
        super(id, title, year);
        this.issue = issue;
        this.publisher = publisher;
    }
    void display() {
        super.display();
        System.out.println("Issue: " + issue);
        System.out.println("Publisher: " + publisher);
    }
    double lateFee(int days) {
        return days;
    }
}
public class LibDetails {
    public static void main(String[] args) {
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );
        Book b2 = new Book();
        Book b3 = new Book(b1);
        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark Allen", 600, 2, true
        );
        Magazine m1 = new Magazine(
            103, "Technology Today", 2025,
            10, "Tech Publications"
        );
        LibraryItem[] items = {b1, b2, b3, r1, m1};
        for (LibraryItem item : items) {
            System.out.println("\nLibrary Item:");
            item.display();
            if (item instanceof ReferenceBook) {
                ReferenceBook ref = (ReferenceBook) item;
                if (!ref.canBorrow()) {
                    System.out.println("Cannot Borrow");
                }
            }
            System.out.println("Late Fee for 5 Days: "+ item.lateFee(5));
        }
       System.out.println("\nTotal Library Items: "+ LibraryItem.count);
    }
}
