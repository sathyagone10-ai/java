
class Book {

    
    String title;
    String author;
    double price;

    
    Book() {
        title = "Java Basics";
        author = "Unknown";
        price = 300.0;
    }

    
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    
    Book(String title, double price) {
        this.title = title;
        this.author = "Not Assigned";
        this.price = price;
    }

    
    void display() {
        System.out.println("Book Title: " + title);
        System.out.println("Book Author: " + author);
        System.out.println("Book Price: " + price);
        System.out.println("--------------------------------");
    }

    
    public static void main(String[] args) {

        
        Book b1 = new Book();

        
        Book b2 = new Book("Python", "Guido van Rossum", 500.0);

       
        Book b3 = new Book("JavaScript", 450.0);

        
        b1.display();
        b2.display();
        b3.display();
    }
}