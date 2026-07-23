package github.ahmedmmordi.rules;

import github.ahmedmmordi.model.Observation;
import github.ahmedmmordi.model.Violation;

import java.util.Optional;

public interface Rule {
    Optional<Violation>evaluate(Observation observation);
}
