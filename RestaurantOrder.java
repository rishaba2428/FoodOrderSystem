public class RestaurantOrder {

        private int orderId;
        private int billAmount;
        private String foodItem;
    private Customer cus;

    RestaurantOrder(int orderId,int billAmount)
    {
        this.setOrderId(345);
        this.setBillAmount(100);
    }

    public RestaurantOrder(Customer cus)
    {
        this.cus=cus;
        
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
    public void startOrder(int order)
    {
        this.billAmount=order*300;

    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = foodItem;
    }

    public Customer getCus() {
        return cus;
    }

    public void setCus(Customer cus) {
        this.cus = cus;
    }
}
