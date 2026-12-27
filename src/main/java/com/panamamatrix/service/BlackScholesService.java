package com.panamamatrix.service;

import org.springframework.stereotype.Service;

@Service
public class BlackScholesService {
    public double calculatePrice(
            double stockPrice,
            double strikePrice,
            double time,
            double rate,
            double volatility,
            String optionType) {

        // Validate inputs
        if (stockPrice <= 0 || strikePrice <= 0 ||
                time <= 0 || volatility <= 0) {
            throw new IllegalArgumentException(
                    "Stock price, strike price, time and volatility must be positive.");
        }

        // Calculate d1 and d2
        double d1 = (Math.log(stockPrice / strikePrice)
                + (rate + 0.5 * volatility * volatility) * time)
                / (volatility * Math.sqrt(time));

        double d2 = d1 - volatility * Math.sqrt(time);

        double price;

        if (optionType.equalsIgnoreCase("CALL")) {

            price = stockPrice * normalCDF(d1)
                    - strikePrice * Math.exp(-rate * time)
                            * normalCDF(d2);

        } else if (optionType.equalsIgnoreCase("PUT")) {

            price = strikePrice * Math.exp(-rate * time)
                    * normalCDF(-d2)
                    - stockPrice * normalCDF(-d1);

        } else {

            throw new IllegalArgumentException(
                    "Option type must be CALL or PUT.");
        }

        return price;
    }

    // Standard normal cumulative distribution function
    private double normalCDF(double x) {

        double t = 1.0 / (1.0 + 0.2316419 * Math.abs(x));

        double d = 0.3989423 *
                Math.exp(-x * x / 2.0);

        double probability = d * t *
                (0.3193815 +
                        t * (-0.3565638 +
                                t * (1.7814779 +
                                        t * (-1.8212560 +
                                                t * 1.3302744))));

        if (x >= 0) {
            return 1.0 - probability;
        } else {
            return probability;
        }
    }

}
