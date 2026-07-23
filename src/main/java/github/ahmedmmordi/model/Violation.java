package github.ahmedmmordi.model;

import java.math.BigDecimal;

public record Violation(String ruleName, String message, BigDecimal fee) {
}
