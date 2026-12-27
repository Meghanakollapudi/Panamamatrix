
package com.panamamatrix.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.util.HashMap;
import java.util.Map;

@RestController
public class JvmMonitoringController {

    @GetMapping("/api/monitoring/jvm")
    public Map<String, Object> getJvmStats() {

        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();

        ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();

        Runtime runtime = Runtime.getRuntime();

        MemoryUsage heap = memoryBean.getHeapMemoryUsage();
        MemoryUsage nonHeap = memoryBean.getNonHeapMemoryUsage();

        Map<String, Object> stats = new HashMap<>();

        stats.put("heapUsed",
                heap.getUsed() / (1024 * 1024));

        stats.put("heapCommitted",
                heap.getCommitted() / (1024 * 1024));

        stats.put("heapMax",
                heap.getMax() / (1024 * 1024));

        stats.put("nonHeapUsed",
                nonHeap.getUsed() / (1024 * 1024));

        stats.put("nonHeapCommitted",
                nonHeap.getCommitted() / (1024 * 1024));

        stats.put("activeThreads",
                threadBean.getThreadCount());

        stats.put("uptime",
                ManagementFactory.getRuntimeMXBean().getUptime() / 1000);

        stats.put("availableProcessors",
                runtime.availableProcessors());

        return stats;
    }
}
