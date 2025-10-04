import abstraction.*;
import implementor.*;

public class Main {
    public static void main(String[] args) {
        Burger burger1 = new CheeseBurger(new BBQFlavor());
        Burger burger2 = new VeganBurger(new ClassicFlavor());
        Burger burger3 = new CheeseBurger(new SpicyFlavor());
        Burger burger4 = new VeganBurger(new SpicyFlavor());

        burger1.makeBurger();
        burger2.makeBurger();
        burger3.makeBurger();
        burger4.makeBurger();
    }
}


















