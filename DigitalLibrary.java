
import java.util.*;

/* Book class */
class Book {
    String title;
    String category;
    int price;

    Book(String title, String category, int price) {
        this.title = title;
        this.category = category;
        this.price = price;
    }
}

/* 2: Node for Single Linked List */
class Node {
    Book book;
    Node next;

    Node(Book book) {
        this.book = book;
        this.next = null;
    }
}

/* 2: Single Linked List Implementation */
class BookLinkedList {

    Node head;

    /* Insert book */
    void insert(Book book) {
        Node newNode = new Node(book);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    /* Display books */
    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.book.title + " | " + temp.book.category + " | ₹" + temp.book.price);
            temp = temp.next;
        }
    }

    /* 1: Linear Search */
    Book search(String title) {

        Node temp = head;

        while (temp != null) {

            if (temp.book.title.equalsIgnoreCase(title)) {
                return temp.book;
            }

            temp = temp.next;
        }

        return null;
    }
}

/* Main Application */

public class DigitalLibrary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        

        /* 2: Linked List for storing books */
        BookLinkedList library = new BookLinkedList();

        library.insert(new Book("Pride and Prejudice", "Classic", 200));
        library.insert(new Book("The Great Gatsby", "Fiction", 250));
        library.insert(new Book("Cosmos", "Science", 300));
        library.insert(new Book("World History", "History", 280));
        library.insert(new Book("Introduction to Algorithms", "Technology", 500));
        library.insert(new Book("The Art of War", "Philosophy", 220));

        /* 3: Stack for recently viewed books */
        Stack<Book> recentViews = new Stack<>();

        /* 3: Queue for purchase requests */
        Queue<Book> purchaseQueue = new LinkedList<>();

        /* 4: HashMap for quick lookup */
        HashMap<String, Book> bookMap = new HashMap<>();

        Node temp = library.head;

        while (temp != null) {
            bookMap.put(temp.book.title, temp.book);
            temp = temp.next;
        }

        int choice;

        do {

            System.out.println("\nDigital Library Menu");
            System.out.println("1. View Books");
            System.out.println("2. Search Book");
            System.out.println("3. Buy Book");
            System.out.println("4. Rent Book");
            System.out.println("5. Recently Viewed Books");
            System.out.println("6. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Books:");
                    library.display();

                    break;

                case 2:

                    System.out.println("Enter book name:");
                    String search = sc.nextLine();

                    /* CO1: Searching Algorithm */
                    Book found = library.search(search);

                    if (found != null) {

                        System.out.println("Book Found: " + found.title);

                        /* CO3: Push into stack */
                        recentViews.push(found);

                    } else {

                        System.out.println("Book not found");

                    }

                    break;

                case 3:

                    System.out.println("Enter book to buy:");
                    String buy = sc.nextLine();

                    Book buyBook = bookMap.get(buy);

                    if (buyBook != null) {

                        /* CO3: Queue operation */
                        purchaseQueue.add(buyBook);

                        System.out.println("Book added to purchase queue");

                    } else {

                        System.out.println("Book not available");

                    }

                    break;

                case 4:

                    System.out.println("Enter book to rent:");
                    String rent = sc.nextLine();

                    Book rentBook = bookMap.get(rent);

                    if (rentBook != null) {

                        int rentPrice = rentBook.price / 2;

                        System.out.println("Book rented: " + rentBook.title + " | Rent Price: ₹" + rentPrice);

                    } else {

                        System.out.println("Book not available");

                    }

                    break;

                case 5:

                    System.out.println("\nRecently Viewed Books:");

                    /* CO3: Stack traversal */
                    for (Book b : recentViews) {
                        System.out.println(b.title);
                    }

                    break;

            }

        } while (choice != 6);

        sc.close();
    }
}