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
public class PassengerManager {

    private ArrayList<Passenger> passengers;

    public PassengerManager() {
        passengers = new ArrayList<>();
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }
    public Passenger findPassenger(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getPassengerId().equals(passengerId)) {
                return p;
            }
        }
        return null;
    }

    public boolean deletePassenger(String passengerId) {
        Passenger p = findPassenger(passengerId);
        if (p == null) {
            return false;
        }
        return passengers.remove(p);
    }

    public void printAllPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers found.");
            return;
        }

        for (Passenger p : passengers) {
            System.out.println("-------------------------");
            System.out.println(p);
        }
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }
}
