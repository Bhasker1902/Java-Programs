class Customer {
    String name;
    int cartCount;
    static int totalProducts = 0;
    Customer(String name) {
        this.name = name;
        cartCount = 0;
    }
    void addProduct(int quantity) {
        cartCount += quantity;
        totalProducts += quantity;
    }
    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Products in Cart: " + cartCount);
        System.out.println();
    }
    static void displayTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}
public class CustProduct {
    public static void main(String[] args) {
        Customer c1 = new Customer("Bhasker");
        Customer c2 = new Customer("Arun");
        Customer c3 = new Customer("Kumar");
        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);
        c1.display();
        c2.display();
        c3.display();
        Customer.displayTotal();
    }
}
