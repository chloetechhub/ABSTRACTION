public class Book {
    String author;
    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }
    void displayDetails(){
        System.out.println("Item Type:Book");
        System.out.println("Title:"+ name);
        System.out.println("Author:"+ author);
        System.out.println("Price"+price);
    }

}
