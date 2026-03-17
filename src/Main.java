public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter and the Chamber of Secrets", "Joanne Kathleen Rowling", 512, true);
        Book book2 = new Book("Harry Potter and the Order of the Phoenix", "Joanne K. Rowling, Jonny Duddle", 464, true);
        Book book3 = new Book("Harry Potter y la cámara secreta", "Joanne Kathleen Rowling", 652, false);

        System.out.println(" Initial State ");
        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        System.out.println("\n Testing Borrowing ");
        book1.borrow();
        book1.borrow();
        book3.borrow();

        System.out.println("\nTesting Returning ");
        book1.returnBook();
        book2.returnBook();

        System.out.println("\n Final State ");
        book1.printInfo();
    }
}