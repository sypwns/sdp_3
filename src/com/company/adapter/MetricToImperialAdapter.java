package com.company.adapter;

import com.company.adapter.adaptee.MetricSystem;
import com.company.adapter.target.ImperialUnitSystem;

/**
 * The Adapter: Bridges the incompatible MetricSystem (Adaptee) to the
 * ImperialUnitSystem (Target) by performing the unit conversion.
 */
public class MetricToImperialAdapter implements ImperialUnitSystem {
    // Composition (Object Adapter): The adapter holds a reference to the adaptee.
    private final MetricSystem metricSystem;

    // Constructor Injection: Good practice for Clean Code/DIP.
    public MetricToImperialAdapter(MetricSystem metricSystem) {
        this.metricSystem = metricSystem;
    }

    // The Adapter implements the Target method and delegates the request to the Adaptee,
    // converting the data format on the fly.
    @Override
    public double getDistanceInMiles() {
        // Conversion logic: Kilometers to Miles (1 km = 0.621371 miles)
        return metricSystem.getDistanceInKilometers() * 0.621371;
    }

    @Override
    public void setDistanceInMiles(double miles) {
        // Conversion logic: Miles to Kilometers
        double km = miles / 0.621371;
        metricSystem.setDistanceInKilometers(km);
    }

    @Override
    public String getUnitName() {
        return "Miles (adapted from " + metricSystem.getUnit() + ")";
    }
}