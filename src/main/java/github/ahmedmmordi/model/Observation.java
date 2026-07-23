package github.ahmedmmordi.model;

import java.time.LocalDate;

public record Observation(String plateNumber, LocalDate date, CarType carType, int speed, boolean isFastened) {
}
