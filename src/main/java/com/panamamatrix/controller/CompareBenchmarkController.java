
package com.panamamatrix.controller;

import com.panamamatrix.engine.heap.HeapPricingEngine;
import com.panamamatrix.engine.offheap.OffHeapPricingEngine;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CompareBenchmarkController {

    private final HeapPricingEngine heapEngine;
    private final OffHeapPricingEngine offHeapEngine;

    public CompareBenchmarkController(
            HeapPricingEngine heapEngine,
            OffHeapPricingEngine offHeapEngine) {

        this.heapEngine = heapEngine;
        this.offHeapEngine = offHeapEngine;
    }

    @GetMapping("/api/benchmark/compare")
    public Map<String, Object> compare(
            @RequestParam(defaultValue = "100000") int iterations) {

        if (iterations < 1 || iterations > 5000000) {
            throw new IllegalArgumentException(
                    "Iterations must be between 1 and 5000000");
        }

        double optionPrice = 10.45;
        int warmupRuns = 3;
        int testRuns = 5;

        // Warm-up
        for (int i = 0; i < warmupRuns; i++) {
            heapEngine.processPrices(optionPrice, iterations);
            offHeapEngine.processPrices(optionPrice, iterations);
        }

        long heapTotal = 0;
        long offHeapTotal = 0;

        // Benchmark runs
        for (int i = 0; i < testRuns; i++) {

            long startHeap = System.nanoTime();
            heapEngine.processPrices(optionPrice, iterations);
            heapTotal += System.nanoTime() - startHeap;

            long startOffHeap = System.nanoTime();
            offHeapEngine.processPrices(optionPrice, iterations);
            offHeapTotal += System.nanoTime() - startOffHeap;
        }

        double heapAverage = heapTotal / (double) testRuns / 1_000_000.0;

        double offHeapAverage = offHeapTotal / (double) testRuns / 1_000_000.0;

        String winner;

        if (heapAverage < offHeapAverage) {
            winner = "HEAP";
        } else if (offHeapAverage < heapAverage) {
            winner = "OFF_HEAP";
        } else {
            winner = "EQUAL";
        }

        Map<String, Object> result = new HashMap<>();

        result.put("iterations", iterations);
        result.put("testRuns", testRuns);
        result.put("heapAverageMs", heapAverage);
        result.put("offHeapAverageMs", offHeapAverage);
        result.put("winner", winner);

        return result;
    }
}
