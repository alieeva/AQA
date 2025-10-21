package practike_7.restaurant_manager;

public class Main {
    public static void main(String[] args) {
        RestaurantMeneger restaurantMeneger = new RestaurantMeneger();

        restaurantMeneger.addNewOrder("Картошка фри");
        restaurantMeneger.addNewOrder("Спагети");
        restaurantMeneger.addNewOrder("Маргарита");
        restaurantMeneger.printOrders();

        restaurantMeneger.deleteOrder("Спагети");
        restaurantMeneger.printOrders();
    }
}
