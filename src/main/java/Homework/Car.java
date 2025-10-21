package Homework;

public class Car {
    String brand;
    int year;

    Car(String someBrand, int someYear){
        this.brand = someBrand;
        this.year = someYear;
    }
    String getBrand(){
        return brand;
    }
    int getYear(){
        return year;
    }

    void print(){
        System.out.println("Марка машины: " + brand + ", год выпуска: " + year);
    }
    void setBrand(String newBrand){
        this.brand = newBrand;
    }
    void setYear(int newYear){
        this.year = newYear;
    }

}
