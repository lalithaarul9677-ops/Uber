package com.uber.model;

import java.time.LocalDateTime;

public class Trip {
    private int id;
    private Rider rider;
    private Driver driver;
    private Location src;
    private Location dest;
    private double fare;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Trip(int id, Rider rider, Driver driver, Location src, Location dest) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.src = src;
        this.dest = dest;
        this.startTime = LocalDateTime.now();
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Rider getRider() {
		return rider;
	}

	public void setRider(Rider rider) {
		this.rider = rider;
	}

	public Driver getDriver() {
		return driver;
	}

	public void setDriver(Driver driver) {
		this.driver = driver;
	}

	public Location getSrc() {
		return src;
	}

	public void setSrc(Location src) {
		this.src = src;
	}

	public Location getDest() {
		return dest;
	}

	public void setDest(Location dest) {
		this.dest = dest;
	}

	public double getFare() {
		return fare;
	}

	public void setFare(double fare) {
		this.fare = fare;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

    
}
