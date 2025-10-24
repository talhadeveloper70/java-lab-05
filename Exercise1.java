import java.util.Scanner;

public class Exercise1 {
    private int bookId;
    private int pages;
    private double price;

    
    public void get() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book ID: ");
        bookId = sc.nextInt();
        System.out.print("Enter Number of Pages: ");
        pages = sc.nextInt();
        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    
    public void show() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Pages: " + pages);
        System.out.println("Price: " + price);
    }

    
    public void set(int id, int p, double pr) {
        bookId = id;
        pages = p;
        price = pr;
    }

    
    public double getPrice() {
        return price;
    }

    
    public static void main(String[] args) {
        Exercise1 b1 = new Exercise1();
        b1.get();
        b1.show();

        Exercise1 b2 = new Exercise1();
        b2.set(102, 320, 450.75);
        System.out.println("\nBook 2 details:");
        b2.show();
        System.out.println("Price of Book 2: " + b2.getPrice());

        
    }
}
