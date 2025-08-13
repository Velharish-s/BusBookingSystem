package com.example.busBoking1.Controller;

import com.example.busBoking1.Service.RouteService;
import com.example.busBoking1.Source.Route;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/route")
@CrossOrigin
public class RouteController {
    @Autowired
    RouteService service;
    @GetMapping("/all")
    public List<Route> getAllRoute(){
        return service.getAllRoute();
    }
    @GetMapping("/{id}")
    public Route getRouteById(@PathVariable int id){
        return service.getRouteById(id);
    }
    @PutMapping("/add")
    public void addRoute(@RequestBody Route route){
        service.addRoute(route);
    }
    @PatchMapping("/update")
    public void updateRoute(@RequestBody Route route){
         service.addRoute(route);
    }
    @PatchMapping("/book/{id}/{index}")
    public void bookTicket(@PathVariable int id,@PathVariable int index){
         service.bookTicket(id,index);
    }
    @PatchMapping("/cancel/{id}/{index}")
    public void cancelTicket(@PathVariable int id,@PathVariable int index){
         service.cancelTicket(id,index);
    }
    @PatchMapping("/{id}/{seatString}")
    public void ticketHandling(@PathVariable int id,@PathVariable String seatString){
        service.ticketHandling(id,seatString);
        for(int i=0;i<seatString.length();i++){
            System.out.print(seatString.charAt(i)+" ");
        }
    }
    @GetMapping("/from/{from}")
    public List<String> customiseFromGetter(@PathVariable String from){
          return service.customiseFromGetter(from);
    }
    @GetMapping("/to/{to}")
    public List<String> customiseToGetter(@PathVariable String to){
        return service.customiseToGetter(to);
    }
    @GetMapping("/{from}/{to}/{date}") //need to work here
    public List<Route> selectedRoute(@PathVariable  String from,@PathVariable  String to, @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)  LocalDate date){
        return service.routes(from,to,date);
    }
    @RequestMapping("/addRouteDate")
    String addRoute(){
        service.addData();
        return "updated";
    }
}
