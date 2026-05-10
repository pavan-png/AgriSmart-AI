package com.iams.repository;

import com.iams.entity.FarmRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmRecordRepository extends JpaRepository<FarmRecord, Long> {
}
