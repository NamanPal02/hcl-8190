package ocp;

public class ExpressShipping implements ShippingCost {
    @Override
    public double calculate(double weight){
        return weight*20;
    }
}
