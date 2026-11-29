package com.example.coded.repository;

import com.example.coded.model.LabAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LabAnalyticsRepository extends JpaRepository<LabAnalytics,Long> {

}
