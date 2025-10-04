package abstraction;

import implementor.Flavor;

public class VeganBurger extends Burger{
    public VeganBurger(Flavor flavor){
        super(flavor);
    }

    @Override
    public void makeBurger(){
        System.out.println("Vegan Burger with " + flavor.addFlavor());
    }
}
