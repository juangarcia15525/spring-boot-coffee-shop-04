package coffee_shop.service;

import coffee_shop.model.Coffee;
import org.springframework.stereotype.Service;

@Service
public class CoffeeShop {

    private final CoffeeMachine coffeeMachine;

    public CoffeeShop(CoffeeMachine coffeeMachine) {
        this.coffeeMachine = coffeeMachine;
    }

    public Coffee orderCoffee() {
        return coffeeMachine.makeCoffee();
    }
}