
package com.panamamatrix.controller;

import com.panamamatrix.engine.offheap.OffHeapPricingEngine;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class OffHeapBenchmarkController {

    private final OffHeapPricingEngine offHeapEngine;

    public OffHeapBenchmarkController(
            OffHeapPricingEngine offHeapEngine) {

        this.offHeapEngine = offHeapEngine;
    }

    @GetMapping("/api/benchmark/offheap")
    public Map<String, Object> benchmarkOffHeap(

            @RequestParam(defaultValue = "100000") int iterations) {

        if (iterations < 1 || iterations > 5000000) {
            throw new IllegalArgumentException(
                    "Iterations must be between 1 and 5000000");
        }

        double optionPrice = 10.45;

        long startTime = System.nanoTime();

        double[] prices = offHeapEngine.processPrices(
                optionPrice, iterations);

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        return Map.of(
                "engine", "OFF_HEAP",
                "iterations", iterations,
                "executionTimeMs", executionTime,
                "firstPrice", prices[0],
                "lastPrice", prices[iterations - 1]);
    }
}
