

interface IBeverage {
    double getCost();
    String getDescription();
}

class Coffee implements IBeverage {
    public double getCost() { return 50.0; }
    public String getDescription() { return "Coffee"; }
}

abstract class BeverageDecorator implements IBeverage {
    protected IBeverage beverage;
    public BeverageDecorator(IBeverage beverage) { this.beverage = beverage; }
    public double getCost() { return beverage.getCost(); }
    public String getDescription() { return beverage.getDescription(); }
}

class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(IBeverage beverage) { super(beverage); }
    public double getCost() { return super.getCost() + 10.0; }
    public String getDescription() { return super.getDescription() + ", Milk"; }
}

class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(IBeverage beverage) { super(beverage); }
    public double getCost() { return super.getCost() + 5.0; }
    public String getDescription() { return super.getDescription() + ", Sugar"; }
}

class ChocolateDecorator extends BeverageDecorator {
    public ChocolateDecorator(IBeverage beverage) { super(beverage); }
    public double getCost() { return super.getCost() + 15.0; }
    public String getDescription() { return super.getDescription() + ", Chocolate"; }
}

class VanillaDecorator extends BeverageDecorator {
    public VanillaDecorator(IBeverage beverage) { super(beverage); }
    public double getCost() { return super.getCost() + 12.0; }
    public String getDescription() { return super.getDescription() + ", Vanilla"; }
}


interface IPaymentProcessor {
    void processPayment(double amount);
    void refundPayment(double amount);
}

class InternalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) { System.out.println("Processing " + amount + " via internal system."); }
    public void refundPayment(double amount) { System.out.println("Refunding " + amount + " via internal system."); }
}

class ExternalPaymentSystemA {
    public void makePayment(double amount) { System.out.println("Making payment of " + amount + " via System A."); }
    public void makeRefund(double amount) { System.out.println("Making refund of " + amount + " via System A."); }
}

class ExternalPaymentSystemB {
    public void sendPayment(double amount) { System.out.println("Sending payment of " + amount + " via System B."); }
    public void processRefund(double amount) { System.out.println("Processing refund of " + amount + " via System B."); }
}

class PaymentAdapterA implements IPaymentProcessor {
    private ExternalPaymentSystemA sys;
    public PaymentAdapterA(ExternalPaymentSystemA sys) { this.sys = sys; }
    public void processPayment(double amount) { sys.makePayment(amount); }
    public void refundPayment(double amount) { sys.makeRefund(amount); }
}

class PaymentAdapterB implements IPaymentProcessor {
    private ExternalPaymentSystemB sys;
    public PaymentAdapterB(ExternalPaymentSystemB sys) { this.sys = sys; }
    public void processPayment(double amount) { sys.sendPayment(amount); }
    public void refundPayment(double amount) { sys.processRefund(amount); }
}



public class Module08 {
    public static void main(String[] args) {

        System.out.println("=== ДЕКОРАТОР ===");
        IBeverage beverage = new Coffee();
        beverage = new MilkDecorator(beverage);
        beverage = new SugarDecorator(beverage);
        beverage = new ChocolateDecorator(beverage);
        beverage = new VanillaDecorator(beverage);
        System.out.println(beverage.getDescription() + " : " + beverage.getCost());

        System.out.println("\n=== АДАПТЕР ===");
        IPaymentProcessor internal = new InternalPaymentProcessor();
        internal.processPayment(100);
        internal.refundPayment(50);

        IPaymentProcessor adapterA = new PaymentAdapterA(new ExternalPaymentSystemA());
        adapterA.processPayment(200);
        adapterA.refundPayment(100);

        IPaymentProcessor adapterB = new PaymentAdapterB(new ExternalPaymentSystemB());
        adapterB.processPayment(300);
        adapterB.refundPayment(150);
    }
}
