package github.ahmedmmordi.service;

import github.ahmedmmordi.model.Fine;
import github.ahmedmmordi.model.Observation;
import github.ahmedmmordi.model.Violation;
import github.ahmedmmordi.rules.Rule;

import java.util.List;
import java.util.Optional;

public class RadarSystem {
    private final List<Rule>rules;
    private final FineRepository fineRepository;

    public RadarSystem(List<Rule>rules, FineRepository fineRepository) {
        this.rules = rules;
        this.fineRepository = fineRepository;
    }

    public Optional<Fine>processObservation(Observation observation) {
        List<Violation> violations = rules.stream()
                .map(rule -> rule.evaluate(observation))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();

        if (violations.isEmpty()) {
            return Optional.empty();
        }

        Fine fine = new Fine(observation.plateNumber(), violations);
        fineRepository.save(fine);
        return Optional.of(fine);
    }
}
