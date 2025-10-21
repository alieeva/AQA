package HomeWork_2;

public class Product {
    String name;
    double price;

    Product(String someName, double somePrice){
        this.name = someName;
        this.price = somePrice;
    }
    String getName(){
        return name;
    }
    double getPrice(){
        return price;
    }
    void setPrice(double newPrice){
        this.price = newPrice;
    }

    public double applyDiscount(double discount){
        return price*(1 - discount / 100);
    }
    void printInfo(){
        System.out.println("Товар: " + name + ", Цена: " + applyDiscount(25) );
    }


}
