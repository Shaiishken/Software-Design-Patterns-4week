package abstraction;

import implementor.Flavor;

public class CheeseBurger extends Burger{
    public CheeseBurger(Flavor flavor){
        super(flavor);
    }

    @Override
    public void makeBurger(){
        System.out.println("Cheese Burger with "+ flavor.addFlavor());
    }
}
