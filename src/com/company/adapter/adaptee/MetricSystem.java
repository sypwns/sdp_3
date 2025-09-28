package com.company.adapter.adaptee;

/**
 * The Adaptee: An existing system that works only with Metric units (Kilometers).
 * This class is treated as unmodifiable.
 */
public class MetricSystem {
    private double distanceInKm;

    public MetricSystem(double distanceInKm) {
        this.distanceInKm = distanceInKm;
    }

    // The method the client CANNOT use directly
    public double getDistanceInKilometers() {
        return distanceInKm;
    }

    public void setDistanceInKilometers(double km) {
        this.distanceInKm = km;
    }

    public String getUnit() {
        return "Kilometers";
    }
}