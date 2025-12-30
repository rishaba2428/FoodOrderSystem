public class Main
{
    public static void main (String[]args)
    {
        Customer customer1=new Customer("biriyani,chapathi","home delivery");
        Customer customer2=new Customer("parota","restaurent");

        HomeDelivery home=new HomeDelivery(345,100);
        RestaurantOrder restaurant=new RestaurantOrder(456,300);


        if(customer1.getDeliveryType()=="home delivery");
        {

            System.out.println(home.getOrderId());
            home.setFoodItem(customer1.getFoodItem());
            System.out.println(home.getFoodItem());
            home.startOrder(2);
            System.out.println(home.getBillAmount());
            System.out.println("order placed");
            home.getCus();
            customer1.getHome();

        }
System.out.println("------------------");


        if(customer2.getDeliveryType()=="RestaurantOrder");
        {

            System.out.println( restaurant.getOrderId());
            restaurant.setFoodItem(customer2.getFoodItem());
            System.out.println( restaurant.getFoodItem());
            restaurant.startOrder(2);
            System.out.println(restaurant.getBillAmount());
            System.out.println("order placed");
        }


    }
}