
package com.panamamatrix.engine.heap;

import org.springframework.stereotype.Service;

@Service
public class HeapPricingEngine {

    public double[] processPrices(double optionPrice, int iterations) {

        // Allocate memory on Java Heap
        double[] prices = new double[iterations];

        // Store option prices in the array
        for (int i = 0; i < iterations; i++) {

            prices[i] = optionPrice;

        }

        return prices;
    }
}
