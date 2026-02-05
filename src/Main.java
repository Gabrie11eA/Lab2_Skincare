public class Main {
    public static void main(String[] args){
        Skincare skincare = new Skincare();

        skincare.setProductType("Moisturizer");
        skincare.setBrandName("Avene");
        skincare.setProductPrice(42);

        skincare.displayInfo();

        System.out.println("Not returned.");
        skincare.setReturned(true);

        skincare.displayInfo();
    }
}
