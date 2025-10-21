package HomeWork_3;

public class Laptop {
    String brand;
    double price;

    Laptop(String someBrand, double somePrice){
        this.brand = someBrand;
        this.price = somePrice;
    }
    String getBrand(){
        return brand;
    }
    double getPrice(){
        return price;
    }
    void setBrand(String newBrand){
        this.brand = newBrand;
    }
    void setPrice(double newPrice){
        this.price = newPrice;
    }
    void print(){
        System.out.println("Ноутбук: " + brand + ", Цена: "+ price);
    }
}
