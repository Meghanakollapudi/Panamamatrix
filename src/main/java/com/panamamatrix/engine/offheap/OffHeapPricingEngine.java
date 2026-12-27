
package com.panamamatrix.engine.offheap;

import org.springframework.stereotype.Service;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

@Service
public class OffHeapPricingEngine {

    public double[] processPrices(double optionPrice, int iterations) {

        double[] results = new double[iterations];

        // Allocate native memory outside Java Heap
        try (Arena arena = Arena.ofConfined()) {

            MemorySegment memory = arena.allocate(
                    ValueLayout.JAVA_DOUBLE,
                    iterations);

            // Write option prices into native memory
            for (int i = 0; i < iterations; i++) {

                memory.set(
                        ValueLayout.JAVA_DOUBLE,
                        (long) i * Double.BYTES,
                        optionPrice);
            }

            // Read values from native memory
            for (int i = 0; i < iterations; i++) {

                results[i] = memory.get(
                        ValueLayout.JAVA_DOUBLE,
                        (long) i * Double.BYTES);
            }

        }

        return results;
    }
}
