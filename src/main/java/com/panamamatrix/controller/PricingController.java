
package com.panamamatrix.controller;

import com.panamamatrix.service.BlackScholesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PricingController {

    private final BlackScholesService pricingService;

    public PricingController(BlackScholesService pricingService) {
        this.pricingService = pricingService;
    }

    @GetMapping("/api/pricing/calculate")
    public Map<String, Object> calculatePrice(
            @RequestParam double stockPrice,
            @RequestParam double strikePrice,
            @RequestParam double time,
            @RequestParam double rate,
            @RequestParam double volatility,
            @RequestParam String optionType) {

        double price = pricingService.calculatePrice(
                stockPrice,
                strikePrice,
                time,
                rate,
                volatility,
                optionType);

        return Map.of(
                "optionType", optionType.toUpperCase(),
                "optionPrice", Math.round(price * 100.0) / 100.0);
    }
}
