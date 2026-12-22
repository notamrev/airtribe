public class Product {
  static int totalProducts = 0; // static variable: one copy shared by all products
  String name; // instance variables: each product has its own
  double price;
  int quantity;

  public static void main(String[] args){
    Product unknown = new Product();
    Product p1 = new Product("Tea", 10.5, 5);
    Product p2 = new Product(p1);
    p2.name = "Coffee";

    System.out.println("Unknown Product: ");
    unknown.display();

    System.out.println("First Product: ");
    p1.display();

    System.out.println("Second Product: ");
    p2.display();
    System.out.println("Second Product Stock Value: " + p2.stockValue());

    System.out.println("Total Products: " + Product.totalProducts);
  }

  Product() {
    name = "Unknown";
    price = 0;
    quantity = 0;
    totalProducts++;
  }

  Product(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
    totalProducts++;
  }

  Product(Product other) {
    this.name = other.name;
    this.price = other.price;
    this.quantity = other.quantity;
    totalProducts++;
  }

  double stockValue() {
    return this.price * this.quantity;
  }

  void display() {
    System.out.println(this.name + " | Rs " + this.price + " | qty " + this.quantity);
  }
}
