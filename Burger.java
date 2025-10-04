package abstraction;
import implementor.Flavor;

public abstract class Burger {
    protected Flavor flavor;

    public Burger(Flavor flavor) {
        this.flavor = flavor;

    }

    public abstract void makeBurger();
}
