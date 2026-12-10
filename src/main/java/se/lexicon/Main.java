package se.lexicon;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.config.ShippingAppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingService;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(ShippingAppConfig.class);

        ShippingService shippingService = context.getBean(ShippingService.class);

        ShippingRequest domesticStandardRequest = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0);
        System.out.println("Shipping cost Domestic and Standard: " + shippingService.quote(domesticStandardRequest));

        ShippingRequest internationalExpressRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0);
        System.out.println("Shipping cost International and Express: " + shippingService.quote(internationalExpressRequest));

        ShippingRequest lightDomesticRequest = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 5.0);
        System.out.println("Shipping cost Domestic and Standard: " + shippingService.quote(lightDomesticRequest));

        ShippingRequest heavyInternationalExpressRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 20.0);
        System.out.println("Shipping cost International and Express: " + shippingService.quote(heavyInternationalExpressRequest));  

        ShippingRequest domesticExpressRequest = new ShippingRequest(Destination.DOMESTIC, Speed.EXPRESS, 20.0);
        System.out.println("Shipping cost Domestic and Express: " + shippingService.quote(domesticExpressRequest));
   
        ShippingRequest internationalStandardRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.STANDARD, 25.0);
        System.out.println("Shipping cost International and Standard: " + shippingService.quote(internationalStandardRequest));
    }
}
