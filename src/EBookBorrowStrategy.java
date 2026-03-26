public class EBookBorrowStrategy implements BorrowStrategy {
    @Override
    public void borrow(String title, User user) {
        System.out.println(user.getName() + " borrowed the e-book: " + title);
    }
}
