package com.example.busBoking1.Controller;

import com.example.busBoking1.Service.BusService;
import com.example.busBoking1.Source.Bus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bus")
@CrossOrigin
public class BusController {
    @Autowired
    BusService service;
    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable int id){
        return service.getBusById(id);
    }
    @PutMapping("/addBus")
    public void addBus(@RequestBody Bus bus){
        service.addBus(bus);
    }
}
