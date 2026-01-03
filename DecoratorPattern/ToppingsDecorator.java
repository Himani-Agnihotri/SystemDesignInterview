abstract class ToppingsDecorator implements Pizza{
    Pizza pizza;
    public ToppingsDecorator(Pizza pizza){
        this.pizza=pizza;
    }
}
