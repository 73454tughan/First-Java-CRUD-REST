package com.tughan.crud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class StatisticsController {

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers/statistics  -- implemented by partner (Cihan, 70407)
    @GetMapping("/customers/statistics")
    public Map<String, Object> statistics() {
        return Map.of(
            "totalCustomers", repository.count(),
            "contributorStudentId", "70407"
        );
    }
}