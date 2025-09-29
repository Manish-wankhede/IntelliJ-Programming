package Lec;

public class OnlineStore {
    public static void main(String[] args) {
        Product electronics = new Electronic("SmartPhone", 500);
        Product clothing = new Electronic("T-Shirt", 200);

        System.out.println(electronics.calculateTax());
        System.out.println(clothing.calculateShippingCost());
    }
}
