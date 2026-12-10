package se.lexicon.calculator;


import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class DomesticExpressShipping implements ShippingCostCalculator {
   
    @PostConstruct
    public void init() {
        IO.println("DomesticExpressShipping initialized");
    }

    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.DOMESTIC && r.speed() == Speed.EXPRESS;
    }

    public double calculate(ShippingRequest r) {
        return 10 + 3.5 * r.weightKg();
    }
}
