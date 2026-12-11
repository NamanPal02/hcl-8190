package ocp;

public class Main {

    public static void main(String[] args) {

        ShippingService service = new ShippingService();

        System.out.println(service.getCost(new StandardShipping(), 5));

        System.out.println(service.getCost(new ExpressShipping(), 5));

        System.out.println(service.getCost(new InternationalShipping(), 5));
    }
}