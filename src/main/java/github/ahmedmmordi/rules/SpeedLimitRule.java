package github.ahmedmmordi.rules;

import github.ahmedmmordi.model.CarType;
import github.ahmedmmordi.model.Observation;
import github.ahmedmmordi.model.Violation;

import java.math.BigDecimal;
import java.util.Optional;

public class SpeedLimitRule implements Rule {
    private final CarType carType;
    private final int maxSpeed;
    private final BigDecimal fee;

    public SpeedLimitRule(CarType carType, int maxSpeed, BigDecimal fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Optional<Violation>evaluate(Observation observation) {
        if (observation.carType() != carType || observation.speed() <= maxSpeed) {
            return Optional.empty();
        }
        return Optional.of(new Violation(
                "speed limit " + carType.name(),
                "speed of " + observation.speed() + " exceeded max allowed " + maxSpeed,
                fee)
        );
    }
}
