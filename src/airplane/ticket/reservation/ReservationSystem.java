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
public class ReservationSystem {

    private LinkedList reservations;
    private Stack undoStack;

    private PassengerManager passengerManager;
    private FlightManager flightManager;

    public ReservationSystem() {
        reservations = new LinkedList();
        undoStack = new Stack(100);

        passengerManager = new PassengerManager();
        flightManager = new FlightManager();
    }

    public PassengerManager getPassengerManager() {
        return passengerManager;
    }

    public FlightManager getFlightManager() {
        return flightManager;
    }

    public boolean createReservation(String ticketId, String passengerId,
            String flightNumber, String seatNumber) {

        Passenger passenger = passengerManager.findPassenger(passengerId);
        Flight flight = flightManager.findFlight(flightNumber);

        if (passenger == null || flight == null) {
            System.out.println("Passenger or Flight not found!");
            return false;
        }

        if (!flight.reserveSeat()) {
            System.out.println("No available seats on this flight.");
            return false;
        }

        Ticket newTicket = new Ticket(ticketId, passenger, flight, seatNumber);
        reservations.add(newTicket);

        System.out.println("Reservation created successfully.");
        return true;
    }

    public boolean deleteReservation(String ticketId) {
        Ticket deleted = reservations.delete(ticketId);

        if (deleted == null) {
            System.out.println("Ticket not found!");
            return false;
        }

        deleted.getFlight().cancelSeat();
        undoStack.push(deleted);

        System.out.println("Reservation deleted. You can undo.");
        return true;
    }

    public boolean undoDelete() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return false;
        }

        Ticket restored = undoStack.pop();
        restored.getFlight().reserveSeat();
        reservations.add(restored);

        System.out.println("Delete undone. Ticket restored.");
        return true;
    }

    public Ticket searchReservation(String ticketId) {
        return reservations.search(ticketId);
    }

    public boolean updateSeat(String ticketId, String newSeat) {
        return reservations.update(ticketId, newSeat);
    }

    public void printAllReservations() {
        reservations.printAll();
    }

    public void displayDeletedTickets() {
        undoStack.display();
    }

    public Ticket searchDeletedTicket(String ticketId) {
        return undoStack.searchByTicketId(ticketId);
    }

    public LinkedList getReservations() {
        return reservations;
    }
    public Stack getUndoStack() {
    return undoStack;
}

}
