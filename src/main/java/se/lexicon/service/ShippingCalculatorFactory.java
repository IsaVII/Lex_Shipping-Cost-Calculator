package se.lexicon.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.model.ShippingRequest;

import java.util.List;

@Component
public class ShippingCalculatorFactory {

    private final List<ShippingCostCalculator> calculators;

    @PostConstruct
    public void init() {
        IO.println("ShippingCalculatorFactory initialized");
    }

    public ShippingCalculatorFactory(List<ShippingCostCalculator> calculators) {
        this.calculators = calculators;
    }

    public ShippingCostCalculator getCalculator(ShippingRequest req) {
        return calculators.stream()
                .filter(c -> c.supports(req))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No calculator for request: " + req));
    }
}
