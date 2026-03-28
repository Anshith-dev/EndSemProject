package p1;
import java.util.*;
import java.io.*;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }
}

public class lms {

    static Scanner sc = new Scanner(System.in);

    static Book books[] = new Book[100];
    static int count = 0;

    static String queue[] = new String[100];
    static int front = 0;
    static int rear = -1;

    static void writeToFile(String msg) {
        try {
            FileWriter fw = new FileWriter("library_output.txt", true);
            fw.write(msg + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File error");
        }
    }

    static void saveAllBooks() {
        try {
            FileWriter fw = new FileWriter("library_output.txt", true);

            fw.write("\n----- Updated Book List -----\n");

            for (int i = 0; i < count; i++) {
                fw.write("ID: " + books[i].id +
                        " | Title: " + books[i].title +
                        " | Author: " + books[i].author +
                        " | Issued: " + books[i].issued + "\n");
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("File error");
        }
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                System.out.println("Book ID already exists.");
                writeToFile("ADD FAILED → ID exists");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books[count++] = new Book(id, title, author);

        System.out.println("Book Added Successfully");
        writeToFile("ADD → " + title);
        saveAllBooks();
    }

    static void displayBooks() {
        if (count == 0) {
            System.out.println("No books available.");
            writeToFile("DISPLAY → No books");
            return;
        }

        System.out.println("----- Library Books -----");

        for (int i = 0; i < count; i++) {
            String entry = "ID: " + books[i].id +
                    " | Title: " + books[i].title +
                    " | Author: " + books[i].author +
                    " | Issued: " + books[i].issued;

            System.out.println(entry);
            writeToFile("DISPLAY → " + entry);
        }
    }

    static void searchBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                System.out.println("Book Found: " + books[i].title);
                writeToFile("SEARCH → Found: " + books[i].title);
                return;
            }
        }

        System.out.println("Book not found.");
        writeToFile("SEARCH → Not found");
    }

    static void issueBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {

                if (books[i].issued) {
                    System.out.println("Book already issued.");
                    writeToFile("ISSUE FAILED → Already issued");
                    return;
                }

                books[i].issued = true;

                System.out.println("Book Issued Successfully");
                writeToFile("ISSUE → " + books[i].title);
                saveAllBooks();
                return;
            }
        }

        System.out.println("Book not found.");
        writeToFile("ISSUE FAILED → Not found");
    }

    static void returnBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {

                if (!books[i].issued) {
                    System.out.println("Book was not issued.");
                    writeToFile("RETURN FAILED → Not issued");
                    return;
                }

                books[i].issued = false;

                System.out.println("Book Returned Successfully");
                writeToFile("RETURN → " + books[i].title);
                saveAllBooks();
                return;
            }
        }

        System.out.println("Book not found.");
        writeToFile("RETURN FAILED → Not found");
    }

    static void reserveBook() {
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        queue[++rear] = name;

        System.out.println("Reservation added for: " + name);
        writeToFile("RESERVE → " + name);
    }

    static void displayQueue() {
        if (front > rear) {
            System.out.println("No reservations.");
            writeToFile("QUEUE → Empty");
            return;
        }

        System.out.println("Reservation Queue:");

        for (int i = front; i <= rear; i++) {
            System.out.println(queue[i]);
            writeToFile("QUEUE → " + queue[i]);
        }
    }

    static void sortBooks() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (books[j].title.compareTo(books[j + 1].title) > 0) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }

        System.out.println("Books sorted successfully");
        writeToFile("SORT → Books sorted");
        saveAllBooks();
    }

    public static void main(String args[]) {
        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Issue 5.Return 6.Reserve 7.Queue 8.Sort 9.Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: addBook(); break;
                case 2: displayBooks(); break;
                case 3: searchBook(); break;
                case 4: issueBook(); break;
                case 5: returnBook(); break;
                case 6: reserveBook(); break;
                case 7: displayQueue(); break;
                case 8: sortBooks(); break;
                case 9: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }
}

