
package com.panamamatrix.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MemoryAnalyticsController {

    @GetMapping("/api/memory/analytics")
    public Map<String, Object> getMemoryAnalytics(
            @RequestParam(defaultValue = "100000") int iterations) {

        if (iterations < 1 || iterations > 5000000) {
            throw new IllegalArgumentException(
                    "Iterations must be between 1 and 5000000");
        }

        // One double requires 8 bytes
        long bytesPerValue = Double.BYTES;

        // Heap engine: one double array
        long heapMemoryBytes = (long) iterations * bytesPerValue;

        // Off-Heap engine: native memory segment
        long offHeapNativeBytes = (long) iterations * bytesPerValue;

        // Off-Heap engine also creates a Java double array
        long offHeapResultHeapBytes = (long) iterations * bytesPerValue;

        Map<String, Object> result = new HashMap<>();

        result.put("iterations", iterations);
        result.put("bytesPerValue", bytesPerValue);

        result.put("heapArrayBytes", heapMemoryBytes);

        result.put("offHeapNativeBytes", offHeapNativeBytes);

        result.put("offHeapResultArrayBytes",
                offHeapResultHeapBytes);

        result.put("offHeapTotalRequestedBytes",
                offHeapNativeBytes + offHeapResultHeapBytes);

        return result;
    }
}
