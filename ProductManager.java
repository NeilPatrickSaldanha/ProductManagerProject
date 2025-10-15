public class ProductManager {
    private String productName;
    private double price;
    
    public ProductManager(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void displayProductInfo() {
        System.out.println("Product: " + productName);
        System.out.println("Price: $" + price);
    }
}