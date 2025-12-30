public class Customer {
    private String foodItem;
    private String deliveryType;
    private int orderId;
    private int billAmount;
    private HomeDelivery home;
    private RestaurantOrder restaurant;

    Customer(String foodItem,String deliveryType)
    {
        this.foodItem=foodItem;
        this.deliveryType=deliveryType;
    }


    Customer(HomeDelivery home)
    {
       this.home=home;
       this.setOrderId(23);
       this.setBillAmount(home.getBillAmount());
    }

    Customer(RestaurantOrder restaurant)
    {
        this.restaurant=restaurant;
        this.setOrderId(233);
        this.setBillAmount(restaurant.getBillAmount());
    }



    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(int billAmount) {
        this.billAmount = billAmount;
    }


    public HomeDelivery getHome() {
        return home;
    }

    public void setHome(HomeDelivery home) {
        this.home = home;
    }

    public RestaurantOrder getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantOrder restaurant) {
        this.restaurant = restaurant;
    }
}
