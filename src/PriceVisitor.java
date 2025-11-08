class PriceVisitor implements Visitor {
    double total = 0;

    public void visit(Book book) { total += book.price;}
    public void visit(Phone phone) { total += phone.price;}
}
