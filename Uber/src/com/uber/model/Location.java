package com.uber.model;

public class Location {
    private double x;
    private double y;

    public Location(double x, double y) {
        this.x = x; 
        this.y = y;
    }

    public double distance(Location other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

    
}