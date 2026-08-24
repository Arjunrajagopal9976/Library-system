package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        IssueDAO issueDAO = new IssueDAO();

        while (true) {

            System.out.println("\n================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Add Member");
            System.out.println("7. View Members");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. View Issue Details");
            System.out.println("11. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println(
                            "\n----- ADD BOOK -----");

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    bookDAO.addBook(
                            title,
                            author,
                            category,
                            quantity
                    );

                    break;

                case 2:

                    bookDAO.displayBooks();
                    break;

                case 3:

                    System.out.print(
                            "Enter title or author: ");

                    String keyword = sc.nextLine();

                    bookDAO.searchBook(keyword);
                    break;

                case 4:

                    System.out.print("Book ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("New Author: ");
                    String newAuthor = sc.nextLine();

                    System.out.print("New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("New Quantity: ");
                    int newQuantity = sc.nextInt();
                    sc.nextLine();

                    bookDAO.updateBook(
                            updateId,
                            newTitle,
                            newAuthor,
                            newCategory,
                            newQuantity
                    );

                    break;

                case 5:

                    System.out.print(
                            "Enter Book ID to delete: ");

                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    bookDAO.deleteBook(deleteId);
                    break;

                case 6:

                    System.out.println(
                            "\n----- ADD MEMBER -----");

                    System.out.print("Name: ");
                    String memberName = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    memberDAO.addMember(
                            memberName,
                            phone,
                            email
                    );

                    break;

                case 7:

                    memberDAO.displayMembers();
                    break;

                case 8:

                    bookDAO.displayBooks();

                    System.out.print(
                            "\nEnter Book ID: ");

                    int bookId = sc.nextInt();

                    memberDAO.displayMembers();

                    System.out.print(
                            "\nEnter Member ID: ");

                    int memberId = sc.nextInt();
                    sc.nextLine();

                    issueDAO.issueBook(
                            bookId,
                            memberId
                    );

                    break;

                case 9:

                    issueDAO.displayIssueDetails();

                    System.out.print(
                            "\nEnter Issue ID: ");

                    int issueId = sc.nextInt();
                    sc.nextLine();

                    issueDAO.returnBook(issueId);

                    break;

                case 10:

                    issueDAO.displayIssueDetails();
                    break;

                case 11:

                    System.out.println(
                            "Thank you for using Library Management System.");

                    sc.close();
                    return;

                default:

                    System.out.println(
                            "Invalid choice.");
            }
        }
    }
}
