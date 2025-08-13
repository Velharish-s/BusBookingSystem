package com.example.busBoking1.Source;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pnr;
    private char gender;
    private int routeDetails;
    private int LogDetails;
    public Passenger(){}

    public Passenger(int pnr, int routeDetails,char gender , int logDetails) {
        this.pnr = pnr;
        this.routeDetails = routeDetails;
        this.gender=gender;
        LogDetails = logDetails;
    }

    public int getPnr() {
        return pnr;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void setPnr(int pnr) {
        this.pnr = pnr;
    }

    public int getRouteDetails() {
        return routeDetails;
    }

    public void setRouteDetails(int routeDetails) {
        this.routeDetails = routeDetails;
    }

    public int getLogDetails() {
        return LogDetails;
    }

    public void setLogDetails(int logDetails) {
        LogDetails = logDetails;
    }
}
