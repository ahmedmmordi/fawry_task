package github.ahmedmmordi.service;

import github.ahmedmmordi.model.Fine;
import github.ahmedmmordi.model.Violation;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FineRepository {
    private final List<Fine>fines = new ArrayList<>();

    public void save(Fine fine) {
        fines.add(fine);
    }

    public Map<String, BigDecimal>getTotalsByPlate() {
        return fines.stream()
                .collect(
                        Collectors.groupingBy(
                                Fine::plateNumber,
                                Collectors.reducing(
                                        BigDecimal.ZERO,
                                        Fine::totalAmount,
                                        BigDecimal::add
                                )
                        )
                );
    }

    public Map<String, Long>getViolatedRuleCounts() {
        return fines.stream()
                .flatMap(
                        fine -> fine.violations().stream()
                )
                .collect(
                        Collectors.groupingBy(
                                Violation::ruleName,
                                Collectors.counting()
                        )
                );
    }
}
