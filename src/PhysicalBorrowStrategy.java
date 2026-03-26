public class PhysicalBorrowStrategy implements BorrowStrategy {
    @Override
    public void borrow(String title, User user) {
        System.out.println("Physical Book: " + title + " has been borrowed by " + user.getName() + ".");
    }
}
