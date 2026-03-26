public class Book implements BookInterface {
    private String title;
    private boolean isAvailable;
    private BorrowStrategy borrowStrategy;

    public Book(String title, BorrowStrategy borrowStrategy) {
        this.title = title;
        this.isAvailable = true;
        this.borrowStrategy = borrowStrategy;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public void borrowBook(User user) {
        if (isAvailable) {
            isAvailable = false;
            borrowStrategy.borrow(title, user);
        } else {
            System.out.println(title + " is not available.");
        }
    }

    @Override
    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
    }
}
