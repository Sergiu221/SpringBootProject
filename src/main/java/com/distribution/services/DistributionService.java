package com.distribution.services;

import com.distribution.models.Element;

import java.util.SortedSet;

public interface DistributionService {

    boolean isSufficientSeatsForExam();

    void distributeCandidatesIntoHalls();

    SortedSet<Element> fillSet();

    void clearDistribution();
}
