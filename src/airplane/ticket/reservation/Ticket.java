/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

/**
 *
 * @author user
 */
public class Ticket {
    private String ticketId;
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;

    public Ticket(String ticketId, Passenger passenger, Flight flight, String seatNumber) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId
                + "\nPassenger: " + passenger.getName()
                + "\nFlight: " + flight.getFlightNumber()
                + "\nFrom: " + flight.getSource()
                + "  To: " + flight.getDestination()
                + "\nDate: " + flight.getDate()
                + "\nSeat: " + seatNumber;
    }
}
