package com.example.busBoking1.Service;

import com.example.busBoking1.Repo.RouteRepo;
import com.example.busBoking1.Source.Route;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RouteService {
    @Autowired
    RouteRepo repo;
    public List<Route> getAllRoute(){
        return repo.findAll();
    }
    public Route getRouteById(int id){
        return  repo.getReferenceById(id);
    }
    public void addRoute(Route route){
        repo.save(route);
    }
    public void bookTicket(int id,int index){
        Route route=repo.getReferenceById(id);
        String seats=route.getSeats();
        String newString="";
        for(int i=0;i<seats.length();i++){
            if(i==index-1 && seats.charAt(index-1)=='0'){
                 newString+='1';
            }
            else{
                newString += seats.charAt(i);
            }
        }
        route.setSeats(newString);
        repo.save(route);
    }
    public void cancelTicket(int id,int index){
        Route route=repo.getReferenceById(id);
        String seats=route.getSeats();
        String newString="";
        for(int i=0;i<seats.length();i++){
            if(i==index-1 && seats.charAt(index-1)=='1'){
                newString+='0';
            }
            else{
                newString += seats.charAt(i);
            }
        }
        route.setSeats(newString);
        repo.save(route);
    }
    public List<String> customiseFromGetter(String from){
        List<Route> allRoutes=repo.findAll();
        List<String> need=new ArrayList<>();
        for (Route allRoute : allRoutes) {
            if (allRoute.getDeparturePlace().contains(from)) {
                if (!need.contains(allRoute.getDeparturePlace())) {
                    need.add(allRoute.getDeparturePlace());
                }
            }
        }
        return need;
    }
    public List<String> customiseToGetter(String to){
        List<Route> allRoutes=repo.findAll();
        List<String> need=new ArrayList<>();
        for (Route allRoute : allRoutes) {
            if (allRoute.getArrivalPlace().contains(to)) {
                if (!need.contains(allRoute.getArrivalPlace())) {
                    need.add(allRoute.getArrivalPlace());
                }
            }
        }
        return need;
    }
    public List<Route> routes(String from, String to, LocalDate date){
        List<Route> allRoutes=repo.findAll();
        List<Route> neededRoutes=new ArrayList<>();
        for (Route allRoute : allRoutes) {
            if (allRoute.getDeparturePlace().equalsIgnoreCase(from) && allRoute.getArrivalPlace().equalsIgnoreCase(to) && allRoute.getDepartureDate().equals(date)) {
                neededRoutes.add(allRoute);
            }
        }
        return neededRoutes;
    }
    public void ticketHandling(int id,String seat){
        Route currentRouteTickets=repo.getReferenceById(id);
        currentRouteTickets.setSeats(seat);
        repo.save(currentRouteTickets);
    }
    public void addData(){
        //bus id 1
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("Coimbatore");
            route.setArrivalPlace("Salem");
            route.setDepartureTime(LocalTime.of(5, 30));
            route.setArrivalTime(LocalTime.of(8, 30));
            route.setPrice(155);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("salem");
            route.setArrivalPlace("coimbatore");
            route.setDepartureTime(LocalTime.of(9, 0));
            route.setArrivalTime(LocalTime.of(11, 10));
            route.setPrice(155);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("coimbatore");
            route.setArrivalPlace("salem");
            route.setDepartureTime(LocalTime.of(11, 30));
            route.setArrivalTime(LocalTime.of(14, 30));
            route.setPrice(155);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("salem");
            route.setArrivalPlace("coimbatore");
            route.setDepartureTime(LocalTime.of(14, 45));
            route.setArrivalTime(LocalTime.of(17, 10));
            route.setPrice(155);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("coimbatore");
            route.setArrivalPlace("salem");
            route.setDepartureTime(LocalTime.of(17, 45));
            route.setArrivalTime(LocalTime.of(20, 45));
            route.setPrice(155);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(1);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("3 Hr");
            route.setDeparturePlace("salem");
            route.setArrivalPlace("coimbatore");
            route.setDepartureTime(LocalTime.of(20, 50));
            route.setArrivalTime(LocalTime.of(23, 10));
            route.setPrice(155);
            repo.save(route);
        }
        //bus id 2
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(2);
            route.setDuriation("5 Hr");
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDeparturePlace("coimbatore");
            route.setArrivalPlace("madurai");
            route.setDepartureTime(LocalTime.of(5, 0));
            route.setArrivalTime(LocalTime.of(10, 10));
            route.setPrice(200);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(2);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("madurai");
            route.setArrivalPlace("coimbatore");
            route.setDepartureTime(LocalTime.of(11, 0));
            route.setArrivalTime(LocalTime.of(16, 0));
            route.setPrice(200);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(2);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("coimbatore");
            route.setArrivalPlace("madurai");
            route.setDepartureTime(LocalTime.of(16, 15));
            route.setArrivalTime(LocalTime.of(22, 30));
            route.setPrice(200);
            repo.save(route);
        }
        //bus id 3
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(3);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("coimbatore");
            route.setArrivalPlace("chennai-KCBT");
            route.setDepartureTime(LocalTime.of(5, 0));
            route.setArrivalTime(LocalTime.of(13, 10));
            route.setPrice(800);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(3);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("chennai-KCBT");
            route.setArrivalPlace("coimbatore");
            route.setDepartureTime(LocalTime.of(15, 0));
            route.setArrivalTime(LocalTime.of(23, 0));
            route.setPrice(800);
            repo.save(route);
        }
        //bus id 4
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(4);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("erode");
            route.setArrivalPlace("chennai-KCBT");
            route.setDepartureTime(LocalTime.of(5, 0));
            route.setArrivalTime(LocalTime.of(12, 30));
            route.setPrice(665);
            repo.save(route);
        }
        for(int i=0;i<10;i++){
            LocalDate today = LocalDate.now().plusDays(i);
            Route route=new Route();
            route.setBusId(4);
            route.setDepartureDate(today);
            route.setArrivalDate(today);
            route.setDuriation("5 Hr");
            route.setDeparturePlace("chennai-KCBT");
            route.setArrivalPlace("erode");
            route.setDepartureTime(LocalTime.of(15, 0));
            route.setArrivalTime(LocalTime.of(23, 0));
            route.setPrice(665);
            repo.save(route);
        }
    }
}
