package com.example.busBoking1.Controller;

import com.example.busBoking1.Service.PassengerService;
import com.example.busBoking1.Source.Passenger;
import org.hibernate.query.NativeQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/passenger")
@CrossOrigin
public class PassengerController {
    @Autowired
    PassengerService service;
    @GetMapping("/{pnr}")
    public Passenger getPassengerById(@PathVariable int pnr){
        return service.getPassengerById(pnr);
    }
    @PutMapping("/addTicket")
    public void addPassenger(@RequestBody Passenger ticket){
        service.addTicket(ticket);
    }
}
