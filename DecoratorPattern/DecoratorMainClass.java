public class DecoratorMainClass {
    public static void main(String args[]){
        Pizza pizza = new MargarittaPizza();
        System.out.println("Pizza Prize is: "+ pizza.getCost());
        System.out.println("Pizza Type is: "+ pizza.getDescription());

        ToppingsDecorator toppingsDecorator = new CheeseToppingsDecorator(pizza);
        System.out.println("Pizza Prize is: "+ toppingsDecorator.getCost());
        System.out.println("Pizza Type is: "+ toppingsDecorator.getDescription());
    }
}
