package com.example.busBoking1.Repo;

import com.example.busBoking1.Source.LogDetail;
import com.example.busBoking1.Source.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogDetailRepo extends JpaRepository<LogDetail,Integer> {
}
