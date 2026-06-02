package com.cg.cgbank.model;

public class Airline {

    private Integer id;
    private String airline;
    private String destination;

    public Airline(Integer id, String airline, String destination) {
        this.id = id;
        this.airline = airline;
        this.destination = destination;
    }

    public Integer getId( ) {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAirline( ) {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getDestination( ) {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}
