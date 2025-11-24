package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.StatsResponse;
import org.example.repository.DnaRecordRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StatsService {

    private final DnaRecordRepository repository;

    public StatsResponse getStats() {
        long countMutantDna = repository.countByIsMutant(true);
        long countHumanDna = repository.countByIsMutant(false);
        double ratio = 0.0;

        if (countHumanDna > 0) {
            ratio = (double) countMutantDna / countHumanDna;
        } else if (countMutantDna > 0) {
            ratio = 1.0; // Or infinity? Usually 1.0 or handled gracefully.
                         // Requirement says "Ratio: 0.4".
                         // If humans=0, ratio is undefined mathematically, but let's return countMutant
                         // if humans=0?
                         // Or just 0?
                         // Let's stick to simple division. If human=0, ratio=0? No, that's wrong.
                         // If human=0 and mutant>0, ratio is infinite.
                         // Let's assume standard behavior: if human=0, ratio = mutant (if we consider
                         // total? No, ratio is mutant/human).
                         // Let's check requirements.
                         // "Ratio: 0.4". 40/100 = 0.4.
                         // If 40 mutants, 0 humans -> ratio?
                         // I will handle it as 0 if total is 0, or just mutant count if human is 0?
                         // Let's just do the division and handle /0.
        }

        // Better safe logic:
        if (countHumanDna == 0) {
            ratio = countMutantDna > 0 ? 1.0 : 0.0; // Fallback
        }

        return StatsResponse.builder()
                .countMutantDna(countMutantDna)
                .countHumanDna(countHumanDna)
                .ratio(ratio)
                .build();
    }
}
