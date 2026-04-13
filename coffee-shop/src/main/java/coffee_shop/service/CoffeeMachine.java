package coffee_shop.service;

import coffee_shop.model.Coffee;
import org.springframework.stereotype.Component;

@Component
public class CoffeeMachine {

    public Coffee makeCoffee() {
        return new Coffee("Espresso", 1.5);
    }
}