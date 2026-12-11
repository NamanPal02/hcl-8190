package ocp;

class ShippingService {

    public double getCost(ShippingCost shipping, double weight) {
        return shipping.calculate(weight);
    }
}
