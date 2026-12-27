
package com.panamamatrix.controller;

import com.panamamatrix.engine.heap.HeapPricingEngine;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HeapBenchmarkController {

    private final HeapPricingEngine heapEngine;

    public HeapBenchmarkController(HeapPricingEngine heapEngine) {
        this.heapEngine = heapEngine;
    }

    @GetMapping("/api/benchmark/heap")
    public Map<String, Object> benchmarkHeap(
            @RequestParam(defaultValue = "100000") int iterations) {

        if (iterations < 1 || iterations > 5000000) {
            throw new IllegalArgumentException(
                    "Iterations must be between 1 and 5000000");
        }

        double optionPrice = 10.45;

        long startTime = System.nanoTime();

        double[] prices = heapEngine.processPrices(
                optionPrice, iterations);

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1_000_000.0;

        return Map.of(
                "engine", "HEAP",
                "iterations", iterations,
                "executionTimeMs", executionTime,
                "firstPrice", prices[0],
                "lastPrice", prices[iterations - 1]);
    }
}
