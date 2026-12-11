package ocp;

public class StandardShipping implements ShippingCost{
    @Override
    public double calculate(double weight){
        return weight * 10;
    }
}
