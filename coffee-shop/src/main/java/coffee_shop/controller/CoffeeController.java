package coffee_shop.controller;

import coffee_shop.model.Coffee;
import coffee_shop.service.CoffeeShop;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoffeeController {

    private final CoffeeShop coffeeShop;

    public CoffeeController(CoffeeShop coffeeShop) {
        this.coffeeShop = coffeeShop;
    }

    @GetMapping("/coffee")
    public String getCoffee() {
        Coffee coffee = coffeeShop.orderCoffee();
        return "Tu café está listo: " + coffee.getName() + " - " + coffee.getPrice() + "€";
    }
}