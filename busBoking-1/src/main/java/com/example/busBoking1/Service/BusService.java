package com.example.busBoking1.Service;

import com.example.busBoking1.Repo.BusRepo;
import com.example.busBoking1.Repo.RouteRepo;
import com.example.busBoking1.Source.Bus;
import com.example.busBoking1.Source.Route;
import org.hibernate.sql.model.PreparableMutationOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class BusService {
    @Autowired
    BusRepo repo;
    public Bus getBusById(int id){
        return repo.getReferenceById(id);
    }
    public void addBus(Bus bus){
        repo.save(bus);
    }
}
