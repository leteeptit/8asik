interface Visitor {
    void visit(Book book);
    void visit(Phone phone);
}

class Book implements Item {
    double price = 2750.0;
    public void accept(Visitor v) { v.visit(this);}
}

class Phone implements Item {
    double price = 350000.0;
    public void accept(Visitor v) { v.visit(this);}

}
