package com.company.adapter.target;

/**
 * The Target: The interface the Client expects to work with (Imperial units).
 */
public interface ImperialUnitSystem {
    double getDistanceInMiles();
    void setDistanceInMiles(double miles);
    String getUnitName();
}