package com.example.busBoking1.Service;

import com.example.busBoking1.Repo.PassengerRepo;
import com.example.busBoking1.Source.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PassengerService {
    @Autowired
    PassengerRepo repo;
    public Passenger getPassengerById(int id){
        return repo.getReferenceById(id);
    }
    public void addTicket(Passenger newTicket){
        repo.save(newTicket);
    }
}
