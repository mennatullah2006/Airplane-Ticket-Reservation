/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class FlightManager {

    private ArrayList<Flight> flights;

    public FlightManager() {
        flights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public Flight findFlight(String flightNumber) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equals(flightNumber)) {
                return f;
            }
        }
        return null;
    }

    public boolean deleteFlight(String flightNumber) {
        Flight f = findFlight(flightNumber);
        if (f == null) {
            return false;
        }
        return flights.remove(f);
    }

    public void printAllFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights found.");
            return;
        }

        for (Flight f : flights) {
            System.out.println("-------------------------");
            System.out.println(f);
        }
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }
}
