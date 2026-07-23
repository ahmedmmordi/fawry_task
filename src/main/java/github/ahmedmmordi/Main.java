package github.ahmedmmordi;

import github.ahmedmmordi.model.CarType;
import github.ahmedmmordi.model.Observation;
import github.ahmedmmordi.report.FinePrinter;
import github.ahmedmmordi.rules.Rule;
import github.ahmedmmordi.rules.SeatbeltRule;
import github.ahmedmmordi.rules.SpeedLimitRule;
import github.ahmedmmordi.service.FineRepository;
import github.ahmedmmordi.service.RadarSystem;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Rule> rules = List.of(
                new SpeedLimitRule(CarType.TRUCK, 60, BigDecimal.valueOf(300)),
                new SpeedLimitRule(CarType.PRIVATE, 80, BigDecimal.valueOf(300)),
                new SeatbeltRule(BigDecimal.valueOf(100))
        );
        FineRepository fineRepository = new FineRepository();
        RadarSystem radarSystem = new RadarSystem(rules, fineRepository);

        List<Observation> observations = List.of(
                new Observation("ABC1234", LocalDate.now(), CarType.PRIVATE, 94, false)
        );
        for (Observation observation : observations) {
            radarSystem.processObservation(observation).ifPresent(FinePrinter::print);
        }

        System.out.println();
        System.out.println("All fines:");
        Map<String, BigDecimal> totals = fineRepository.getTotalsByPlate();
        totals.forEach((plate, total) -> System.out.println(plate + " : " + total.toBigInteger() + " EGP"));

        System.out.println();
        System.out.println("Violated rules count:");
        Map<String, Long> counts = fineRepository.getViolatedRuleCounts();
        counts.forEach((rule, count) -> System.out.println(rule + " : " + count));
    }
}
