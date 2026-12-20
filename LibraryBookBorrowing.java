package library;
import java.util.Scanner;

public class LibraryBookBorrowing {

    static int[] bookIds = {101, 102, 103, 104, 105};

    static String[] bookNames = {
        "Java Programming",
        "Python Basics",
        "Data Structures",
        "Operating Systems",
        "Database Systems"
    };
    
    static boolean[] borrowed = {
        false, false, false, false, false
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println(
                "\n===== LIBRARY BOOK BORROWING SYSTEM =====");

            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Book List ---");

                    for (int i = 0; i < bookIds.length; i++) {

                        System.out.println(
                            "Book ID: " + bookIds[i]
                            + ", Name: " + bookNames[i]
                            + ", Status: "
                            + (borrowed[i]
                            ? "Borrowed" : "Available"));
                    }
                    break;

                case 2:
                    System.out.print(
                        "Enter Book ID to borrow: ");

                    int borrowId = sc.nextInt();
                    int borrowIndex = -1;

                    for (int i = 0; i < bookIds.length; i++) {

                        if (bookIds[i] == borrowId) {
                            borrowIndex = i;
                            break;
                        }
                    }

                    if (borrowIndex == -1) {
                        System.out.println("Invalid Book ID!");

                    } else if (borrowed[borrowIndex]) {

                        System.out.println(
                            "Book is already borrowed!");

                    } else {

                        borrowed[borrowIndex] = true;

                        System.out.println(
                            "Book borrowed successfully!");

                        System.out.println(
                            "Book Name: "
                            + bookNames[borrowIndex]);
                    }
                    break;

                case 3:
                    System.out.print(
                        "Enter Book ID to return: ");

                    int returnId = sc.nextInt();
                    int returnIndex = -1;

                    for (int i = 0; i < bookIds.length; i++) {

                        if (bookIds[i] == returnId) {
                            returnIndex = i;
                            break;
                        }
                    }

                    if (returnIndex == -1) {

                        System.out.println("Invalid Book ID!");

                    } else if (!borrowed[returnIndex]) {

                        System.out.println(
                            "Book has not been borrowed!");

                    } else {

                        borrowed[returnIndex] = false;

                        System.out.println(
                            "Book returned successfully!");

                        System.out.println(
                            "Book Name: "
                            + bookNames[returnIndex]);
                    }
                    break;

                case 4:
                    System.out.println(
                        "Thank you for using the library system!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }   
}
