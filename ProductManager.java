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
    /**
     * Calculates the discounted price based on the given percentage.
     * Returns the original price if the discount percentage is invalid.
     * @param discountPercentage The percentage of discount to apply (0-100)
     * @return The final price after applying the discount
     */
    public double calculateDiscount(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            System.out.println("Invalid discount percentage");
            return price;
        }
        double discountAmount = price * (discountPercentage / 100);
        return price - discountAmount;
    }
}