package ocp;

public class InternationalShipping implements ShippingCost {
    @Override
    public double calculate(double weight){
        return weight * 50;
    }
}
