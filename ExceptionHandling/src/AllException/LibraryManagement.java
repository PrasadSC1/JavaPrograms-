package AllException;

import java.util.Scanner;

// Custom exception for when a book is not found
class BookNotFoundException extends Exception {
	public BookNotFoundException(String message) {
		super(message);
	}
}

// Custom exception for when a user is invalid
class InvalidUserException extends Exception {
	public InvalidUserException(String message) {
		super(message);
	}
}

public class LibraryManagement {

	// Method to check if a book is available in the library
	static boolean isBookAvailable(String book) throws BookNotFoundException {
		String[] books = { "Math", "English", "Chemistry" };
		for (String b : books) {
			if (b.equalsIgnoreCase(book)) {
				return true;
			}
		}
		throw new BookNotFoundException("The book '" + book + "' is not available in the library.");
	}

	// Method to check if the user is valid
	static boolean isUserValid(String id) throws InvalidUserException {
		String[] registeredUsers = { "101", "102", "103" };
		for (String userId : registeredUsers) {
			if (userId.equals(id)) {
				return true;
			}
		}
		throw new InvalidUserException("The user with ID '" + id + "' is not registered.");
	}

	// Method for checking out a book
	static void checkoutBook(String book, String userId) {
		try {
			if (isBookAvailable(book) && isUserValid(userId)) {
				System.out.println("Book '" + book + "' has been successfully checked out by user ID: " + userId);
			}
		} catch (BookNotFoundException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (InvalidUserException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			System.out.println("Checkout process complete.");
		}
	}

	// Method for returning a book
	static void returnBook(String book, String userId) {
		try {
			if (isBookAvailable(book) && isUserValid(userId)) {
				System.out.println("Book '" + book + "' has been successfully returned by user ID: " + userId);
			}
		} catch (BookNotFoundException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (InvalidUserException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			System.out.println("Return process complete.");
		}
	}

	// Main program
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the book name: ");
		String book = sc.nextLine();

		System.out.print("Enter the user ID: ");
		String userId = sc.nextLine();

		System.out.println("\n1. Checkout Book\n2. Return Book");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			checkoutBook(book, userId);
			break;
		case 2:
			returnBook(book, userId);
			break;
		default:
			System.out.println("Invalid choice! Please select either 1 or 2.");
		}

		sc.close();
	}
}
