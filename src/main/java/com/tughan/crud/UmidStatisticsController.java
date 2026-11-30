package com.tughan.crud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class UmidStatisticsController {

    private final CustomerRepository repository;

    public UmidStatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers/statistics
    @GetMapping("/customers/statistics/umid")
    public Map<String, Object> statistics() {
        return Map.of(
            "totalCustomers", repository.count(),
            "contributorStudentId", "72995"
        );
    }
}
