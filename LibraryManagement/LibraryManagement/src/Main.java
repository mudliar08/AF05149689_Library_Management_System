import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookDAO dao = new BookDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. View All Books");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Enter Copies: ");
                    int copies = sc.nextInt();
                    dao.addBook(new Book(title, author, genre, copies));
                    break;

                case 2:
                    System.out.print("Enter Book ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();
                    System.out.print("Enter New Genre: ");
                    String newGenre = sc.nextLine();
                    System.out.print("Enter New Copies: ");
                    int newCopies = sc.nextInt();
                    dao.updateBook(new Book(id, newTitle, newAuthor, newGenre, newCopies));
                    break;

                case 3:
                    System.out.print("Enter Book ID to delete: ");
                    int delId = sc.nextInt();
                    dao.deleteBook(delId);
                    break;

                case 4:
                    List<Book> books = dao.getAllBooks();
                    System.out.println("ID\tTitle\tAuthor\tGenre\tCopies");
                    for (Book b : books) {
                        System.out.println(b.getId() + "\t" + b.getTitle() + "\t" + b.getAuthor() + "\t" + b.getGenre() + "\t" + b.getCopies());
                    }
                    break;
            }
        } while (choice != 0);

        sc.close();
        System.out.println("Exiting system...");
    }
}