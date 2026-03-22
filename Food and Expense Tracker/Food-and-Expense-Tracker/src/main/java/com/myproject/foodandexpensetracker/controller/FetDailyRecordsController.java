package com.myproject.foodandexpensetracker.controller;

import com.myproject.foodandexpensetracker.entity.FetDailyRecordsEntity;
import com.myproject.foodandexpensetracker.repository.FetDailyRecordsRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/records")
public class FetDailyRecordsController {

    private final FetDailyRecordsRepository repository;

    public FetDailyRecordsController(FetDailyRecordsRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FetDailyRecordsEntity addRecord(@RequestBody FetDailyRecordsEntity record) {
        return repository.save(record);
    }

    @GetMapping("/{date}")
    public List<FetDailyRecordsEntity> getRecordsByDate(@PathVariable String date) {
        return repository.findByDate(Date.valueOf(date));
    }

    @PutMapping("/{id}")
    public FetDailyRecordsEntity updateRecord(@PathVariable Long id, @RequestBody FetDailyRecordsEntity record) {
        record.setId(id);
        return repository.save(record);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRecord(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
