public class Main {
    public static void main(String[] args) {

        // Singleton: one library instance
        LibraryService library = LibraryService.getInstance();

        // Observer: attach notification listener
        library.addObserver(new NotificationObserver());

        // Factory: create books without calling new EBook/PhysicalBook directly
        library.addBook(BookFactory.createBook("ebook",      "Harry Potter"));
        library.addBook(BookFactory.createBook("physical",   "Lord of the Rings"));
        library.addBook(BookFactory.createBook("historical", "Sapiens"));

        User john = new User("John", true);
        User jane = new User("Jane");

        System.out.println("=== Borrowing ===");
        library.borrowBook("Harry Potter", john);       // success
        library.borrowBook("Harry Potter", jane);       // not available
        library.borrowBook("Lord of the Rings", jane);  // success
        library.borrowBook("Sapiens", john);            // success

        System.out.println("\n=== Returning ===");
        library.returnBook("Harry Potter");
        library.borrowBook("Harry Potter", jane);       // now available
    }
}
