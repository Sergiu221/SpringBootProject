package com.distribution.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.distribution.entities.Distribution;
import com.distribution.entities.DistributionId;

@Repository
public interface DistributionRepository extends JpaRepository<Distribution, DistributionId> {

}
