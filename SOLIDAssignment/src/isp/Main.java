package isp;

public class Main {

    public static void main(String[] args) {

        BasicPrinter basic = new BasicPrinter();
        basic.print();

        MultiFunctionPrinter multi = new MultiFunctionPrinter();
        multi.print();
        multi.scan();
        multi.fax();
    }
}