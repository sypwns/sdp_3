package com.company.adapter.client;

import com.company.adapter.MetricToImperialAdapter;
import com.company.adapter.adaptee.MetricSystem;
import com.company.adapter.target.ImperialUnitSystem;

public class Client {
    public static void main(String[] args) {
        System.out.println("--- Adapter Pattern Demonstration: Unit Conversion ---");

        // 1. Create the Adaptee (the incompatible object)
        MetricSystem metricTrip = new MetricSystem(100); // 100 Kilometers

        // 2. Create the Adapter, wrapping the Adaptee instance
        ImperialUnitSystem adaptedTrip = new MetricToImperialAdapter(metricTrip);

        // 3. The Client uses the adapted object through the Target interface,
        // expecting Imperial units (Miles).
        System.out.println("\nClient reads the distance:");
        System.out.println("Distance: " + adaptedTrip.getDistanceInMiles() + " " + adaptedTrip.getUnitName());

        // 4. The Client can also set a value in Imperial units.
        System.out.println("\nClient sets a new distance of 50 Miles...");
        adaptedTrip.setDistanceInMiles(50);

        // Check the results: The Client sees 50 Miles, but the underlying Adaptee
        // stored the converted Metric value (Kilometers).
        System.out.println("Adapted Distance (Miles): " + adaptedTrip.getDistanceInMiles());
        System.out.println("Original System Value (Kilometers): " + metricTrip.getDistanceInKilometers());
    }
}