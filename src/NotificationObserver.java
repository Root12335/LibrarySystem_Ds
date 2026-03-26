public class NotificationObserver implements LibraryObserver {
    @Override
    public void onBookBorrowed(String bookTitle, String userName) {
        System.out.println("[Notification] " + userName + " has borrowed: " + bookTitle);
    }

    @Override
    public void onBookReturned(String bookTitle) {
        System.out.println("[Notification] Book returned: " + bookTitle);
    }
}
