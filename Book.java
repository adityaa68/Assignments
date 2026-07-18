import java.util.Scanner;

class Book {
    int bookId;
    String title;
    String author;
    double price;
    int quantity;

    static String libraryName = "Central Library";
    static int totalBooksCreated = 0;

    Book() {
        totalBooksCreated++;
    }

    Book(int id, String t, String a, double p, int q) {
        bookId = id;
        title = t;
        author = a;
        price = p;
        quantity = q;
        totalBooksCreated++;
    }

    Book(Book b) {
        bookId = b.bookId;
        title = b.title;
        author = b.author;
        price = b.price;
        quantity = b.quantity;
        totalBooksCreated++;
    }

    void displayDetails() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: " + price + " | Qty: " + quantity);
    }

    void updatePrice(double newPrice) {
        price = newPrice;
    }

    void updatePrice(double newPrice, double discountPercentage) {
        price = newPrice - (newPrice * discountPercentage / 100.0);
    }

    void purchaseBook(int qty) {
        if (quantity >= qty) {
            quantity -= qty;
        } else {
            System.out.println("Not enough stock.");
        }
    }

    void purchaseBook(int qty, boolean applyDiscount) {
        if (quantity >= qty) {
            quantity -= qty;
            if (applyDiscount) {
                System.out.println("Discount applied to purchase!");
            }
        } else {
            System.out.println("Not enough stock.");
        }
    }

    void restockBook(int qty) {
        quantity += qty;
    }

    static void displayLibraryInfo() {
        System.out.println("Library Name: " + libraryName);
    }

    static void displayTotalBooks() {
        System.out.println("Total Books Created: " + totalBooksCreated);
    }
}

class PrintedBook extends Book {
    int numPages;
    String publisher;

    PrintedBook(int id, String t, String a, double p, int q, int np, String pub) {
        super(id, t, a, p, q);
        numPages = np;
        publisher = pub;
    }

    void displayDetails() {
        super.displayDetails();
        System.out.println("Pages: " + numPages + " | Publisher: " + publisher);
        System.out.println();
    }
}

class EBook extends Book {
    double fileSize;
    String fileFormat;

    EBook(int id, String t, String a, double p, int q, double fs, String ff) {
        super(id, t, a, p, q);
        fileSize = fs;
        fileFormat = ff;
    }

    void displayDetails() {
        super.displayDetails();
        System.out.println("File Size: " + fileSize + "MB | Format: " + fileFormat);
        System.out.println();
    }
}

class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] library = new Book[100];
        int count = 0;

        while (true) {
            System.out.println("1. Add Printed Book\n2. Add EBook\n3. Display Books\n4. Search by ID\n5. Purchase\n6. Restock\n7. Update Price\n8. Library Info\n9. Total Books Created\n10. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            System.out.println();

            if (choice == 1) {
                System.out.print("Enter ID, Title, Author, Price, Qty, Pages, Publisher: ");
                library[count++] = new PrintedBook(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble(), sc.nextInt(), sc.nextInt(), sc.next());
            } else if (choice == 2) {
                System.out.print("Enter ID, Title, Author, Price, Qty, Size(MB), Format: ");
                library[count++] = new EBook(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble(), sc.nextInt(), sc.nextDouble(), sc.next());
            } else if (choice == 3) {
                for (int i = 0; i < count; i++) {
                    library[i].displayDetails();
                }
            } else if (choice == 4) {
                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();
                for (int i = 0; i < count; i++) {
                    if (library[i].bookId == id) {
                        library[i].displayDetails();
                    }
                }
            } else if (choice == 5) {
                System.out.print("Enter ID and Qty to purchase: ");
                int id = sc.nextInt();
                int qty = sc.nextInt();
                for (int i = 0; i < count; i++) {
                    if (library[i].bookId == id) {
                        library[i].purchaseBook(qty, true);
                    }
                }
            } else if (choice == 6) {
                System.out.print("Enter ID and Qty to restock: ");
                int id = sc.nextInt();
                int qty = sc.nextInt();
                for (int i = 0; i < count; i++) {
                    if (library[i].bookId == id) {
                        library[i].restockBook(qty);
                    }
                }
            } else if (choice == 7) {
                System.out.print("Enter ID, New Price, and Discount %: ");
                int id = sc.nextInt();
                double price = sc.nextDouble();
                double discount = sc.nextDouble();
                for (int i = 0; i < count; i++) {
                    if (library[i].bookId == id) {
                        library[i].updatePrice(price, discount);
                    }
                }
            } else if (choice == 8) {
                Book.displayLibraryInfo();
                System.out.println();
            } else if (choice == 9) {
                Book.displayTotalBooks();
                System.out.println();
            } else if (choice == 10) {
                break;
            }
        }
        sc.close();
    }
}
