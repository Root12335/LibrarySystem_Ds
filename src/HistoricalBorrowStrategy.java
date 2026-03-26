public class HistoricalBorrowStrategy implements BorrowStrategy {
    @Override
    public void borrow(String title, User user) {
        System.out.println("Historical Book: " + title + " has been borrowed by " + user.getName() + ".");
    }
}
