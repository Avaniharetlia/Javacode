class Product {     protected int productID;     protected String productName;     protected double price;     public Product(int productID, String productName, double price) {         this.productID = productID;         this.productName = productName; 
        this.price = price; 
    } 
    public void displayDetails() { 
        System.out.println("Product ID: " + productID); 
        System.out.println("Product Name: " + productName); 
        System.out.println("Price: " + price); 
    } 
    public double calculateDiscount(double percent) { 
        return price - (price * percent / 100); 
    } 
} 
class Clothing extends Product {     protected String size;     protected String material; 
 
    public Clothing(int productID, String productName, double price, String size, String material) {         super(productID, productName, price); 
        this.size = size;         this.material = material;     } 
    public void displayDetails() {         super.displayDetails(); 
        System.out.println("Size: " + size); 
        System.out.println("Material: " + material); 
    } 
} 
class MenClothing extends Clothing {     private String type; // formal, casual 
    public MenClothing(int productID, String productName, double price, String size, String material, String type) {         super(productID, productName, price, size, material); 
        this.type = type; 
    } 
    public void displayDetails() {         super.displayDetails(); 
        System.out.println("Type: " + type); 
    } 
} 
public class ClothingTest {     public static void main(String[] args) { 
        MenClothing shirt = new MenClothing(101, "Formal Shirt", 1200, "L", "Cotton", "Formal");         shirt.displayDetails(); 
        System.out.println("Discounted Price (10%): " + shirt.calculateDiscount(10)); 
    } 
} 

