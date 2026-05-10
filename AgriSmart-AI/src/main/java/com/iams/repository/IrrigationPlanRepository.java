package com.iams.repository;

import com.iams.entity.IrrigationPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IrrigationPlanRepository extends JpaRepository<IrrigationPlan, Long> {
}
