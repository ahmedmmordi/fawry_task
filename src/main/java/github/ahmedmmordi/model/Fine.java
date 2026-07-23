package github.ahmedmmordi.model;

import java.math.BigDecimal;
import java.util.List;

public record Fine(String plateNumber, List<Violation>violations) {
    public BigDecimal totalAmount() {
        return violations.stream()
                .map(Violation::fee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
