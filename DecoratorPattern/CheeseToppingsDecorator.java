public class CheeseToppingsDecorator extends ToppingsDecorator{
    public CheeseToppingsDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + "Added Cheese";
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 20;
    }
}
