public interface LibraryObserver {
    void onBookBorrowed(String bookTitle, String userName);
    void onBookReturned(String bookTitle);
}
