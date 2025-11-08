public class Main {
    public static void main(String[] args) {
        Item[] items = { new Book(), new Phone()};
        PriceVisitor visitor = new PriceVisitor();

        for (Item i : items) i.accept(visitor);

        System.out.println("Total price: " +visitor.total);
    }
}