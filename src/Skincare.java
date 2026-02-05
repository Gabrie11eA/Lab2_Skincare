/**
 * Java class for skincare product info
  */

public class Skincare {
    private String productType;
    private String brandName;
    private double productPrice;
    private boolean isReturned;

    /**
     * The constructor for this class initiates the values for productPrice and isReturned
     */

    public Skincare(){
        productPrice = 0;
        isReturned = false;
    }

    /**
     * A setter for the attribute productType
     * @param productType: A string
     */

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductType() {
        return productType;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandName() {
        return brandName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }

    public void displayInfo(){
        System.out.println("Product type: " +productType);
        System.out.println("Brand name: " +brandName);
        System.out.println("Product price: " +productPrice);
        System.out.println("Status: " +isReturned);
    }
}
