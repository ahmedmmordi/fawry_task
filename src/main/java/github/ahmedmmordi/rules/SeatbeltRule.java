package github.ahmedmmordi.rules;

import github.ahmedmmordi.model.Observation;
import github.ahmedmmordi.model.Violation;

import java.math.BigDecimal;
import java.util.Optional;

public class SeatbeltRule implements Rule {
    private final BigDecimal fee;
    public SeatbeltRule(BigDecimal fee) {
        this.fee = fee;
    }

    @Override
    public Optional<Violation> evaluate(Observation observation) {
        if (observation.isFastened()) {
            return Optional.empty();
        }
        return Optional.of(new Violation(
                "seatbelt",
                "seatbelt not fastened",
                fee)
        );
    }
}
