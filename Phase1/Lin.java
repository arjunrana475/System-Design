import java.util.*;
import java.time.LocalDate;

// ================= MEMBER =================

abstract class Member {
    private final String id;
    private final String name;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract int getBorrowLimit();
}

class Student extends Member {

    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }
}

class Teacher extends Member {

    public Teacher(String id, String name) {
        super(id, name);
    }

    @Override
    public int getBorrowLimit() {
        return 5;
    }
}

// ================= BOOK =================

class Book {
    private final String isbn;
    private final String title;
    private final String author;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAuthor() {
        return author;
    }
}

// ================= BOOK COPY =================

enum BookStatus {
    AVAILABLE,
    BORROWED,
    DAMAGED
}

class BookCopy {
    private final String copyId;
    private final Book book;
    private BookStatus status;

    public BookCopy(String copyId, Book book) {
        this.copyId = copyId;
        this.book = book;
        this.status = BookStatus.AVAILABLE;
    }

    public String getCopyId() {
        return copyId;
    }

    public Book getBook() {
        return book;
    }

    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public void borrow() {
        if (!isAvailable()) {
            throw new IllegalStateException("Book unavailable");
        }

        status = BookStatus.BORROWED;
    }

    public void returnBook() {
        if (status != BookStatus.BORROWED) {
            throw new IllegalStateException("Book is not borrowed");
        }

        status = BookStatus.AVAILABLE;
    }

    public void markDamaged() {
        if (!isAvailable()) {
            throw new IllegalStateException("Book must be available");
        }

        status = BookStatus.DAMAGED;
    }
}

// ================= BORROWING RECORD =================

class BorrowingRecord {
    private final Member member;
    private final BookCopy bookCopy;
    private final LocalDate borrowDate;
    private LocalDate returnDate;

    public BorrowingRecord(Member member, BookCopy bookCopy) {
        this.member = member;
        this.bookCopy = bookCopy;
        this.borrowDate = LocalDate.now();
    }

    public Member getMember() {
        return member;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public void closeRecord() {
        if (!isActive()) {
            throw new IllegalStateException("Already returned");
        }

        returnDate = LocalDate.now();
    }

    public void displayRecord() {
        System.out.println(
            member.getName() + " | " +
            bookCopy.getBook().getTitle() + " | " +
            bookCopy.getCopyId() + " | " +
            borrowDate + " | " +
            (isActive() ? "Not returned" : returnDate)
        );
    }
}

// ================= NOTIFICATION =================

interface NotificationGateway {
    void send(Member member, String message);
}

class EmailNotification implements NotificationGateway {

    @Override
    public void send(Member member, String message) {
        System.out.println(
            "Email to " + member.getName() + ": " + message
        );
    }
}

class SmsNotification implements NotificationGateway {

    @Override
    public void send(Member member, String message) {
        System.out.println(
            "SMS to " + member.getName() + ": " + message
        );
    }
}

// ================= LIBRARY =================

class Library {
    private final Map<String, BookCopy> copies = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();

    public void addBookCopy(BookCopy copy) {
        if (copies.putIfAbsent(copy.getCopyId(), copy) != null) {
            throw new IllegalArgumentException("Duplicate copy ID");
        }
    }

    public void registerMember(Member member) {
        if (members.putIfAbsent(member.getId(), member) != null) {
            throw new IllegalArgumentException("Duplicate member ID");
        }
    }

    public BookCopy getBookCopy(String copyId) {
        return copies.get(copyId);
    }

    public Member getMember(String memberId) {
        return members.get(memberId);
    }

    public void searchBook(String title) {
        for (BookCopy copy : copies.values()) {

            if (copy.getBook().getTitle().equalsIgnoreCase(title)) {
                System.out.println(
                    copy.getCopyId() + " | " +
                    copy.getBook().getTitle() + " | " +
                    (copy.isAvailable() ? "Available" : "Unavailable")
                );
            }
        }
    }
}

// ================= LIBRARY SERVICE =================

class LibraryService {
    private final Library library;
    private final NotificationGateway notification;

    private final List<BorrowingRecord> records = new ArrayList<>();

    public LibraryService(
        Library library,
        NotificationGateway notification
    ) {
        this.library = Objects.requireNonNull(library);
        this.notification = Objects.requireNonNull(notification);
    }

    private int getBorrowedCount(Member member) {
        int count = 0;

        for (BorrowingRecord record : records) {
            if (record.isActive() &&
                record.getMember().getId().equals(member.getId())) {
                count++;
            }
        }

        return count;
    }

    public void borrowBook(String memberId, String copyId) {

        Member member = library.getMember(memberId);
        BookCopy copy = library.getBookCopy(copyId);

        if (member == null || copy == null) {
            System.out.println("Invalid member or book copy");
            return;
        }

        if (getBorrowedCount(member) >= member.getBorrowLimit()) {
            System.out.println("Borrowing limit reached");
            return;
        }

        if (!copy.isAvailable()) {
            System.out.println("Book is unavailable");
            return;
        }

        copy.borrow();

        records.add(new BorrowingRecord(member, copy));

        notification.send(
            member,
            "Successfully borrowed " + copy.getBook().getTitle()
        );
    }

    public void returnBook(String memberId, String copyId) {

        for (BorrowingRecord record : records) {

            if (record.isActive() &&
                record.getMember().getId().equals(memberId) &&
                record.getBookCopy().getCopyId().equals(copyId)) {

                record.getBookCopy().returnBook();
                record.closeRecord();

                notification.send(
                    record.getMember(),
                    "Successfully returned " +
                    record.getBookCopy().getBook().getTitle()
                );

                return;
            }
        }

        System.out.println("No active borrowing record found");
    }

    public void showBorrowingHistory() {
        for (BorrowingRecord record : records) {
            record.displayRecord();
        }
    }
}

// ================= MAIN =================

public class Lin{

    public static void main(String[] args) {

        Library library = new Library();

        LibraryService service = new LibraryService(
            library,
            new EmailNotification()
        );

        Book book = new Book(
            "ISBN101",
            "Atomic Habits",
            "James Clear"
        );

        library.addBookCopy(new BookCopy("B101", book));
        library.addBookCopy(new BookCopy("B102", book));
        library.addBookCopy(new BookCopy("B103", book));

        library.registerMember(new Student("S101", "Arjun"));
        library.registerMember(new Teacher("T101", "Rahul"));

        service.borrowBook("S101", "B101");
        service.borrowBook("T101", "B102");

        System.out.println("\nSearch Results:");
        library.searchBook("Atomic Habits");

        service.returnBook("S101", "B101");

        System.out.println("\nBorrowing History:");
        service.showBorrowingHistory();
    }
}