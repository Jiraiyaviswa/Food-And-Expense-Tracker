package com.myproject.foodandexpensetracker.repository;

import com.myproject.foodandexpensetracker.entity.FetDailyRecordsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Date;
import java.util.List;

public interface FetDailyRecordsRepository extends JpaRepository<FetDailyRecordsEntity, Long> {
    List<FetDailyRecordsEntity> findByDate(Date date);
}
