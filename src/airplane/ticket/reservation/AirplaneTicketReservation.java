/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package airplane.ticket.reservation;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class AirplaneTicketReservation {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       new SimpleGUI();
        Scanner input = new Scanner(System.in);
        ReservationSystem system = new ReservationSystem();

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" AIRPLANE TICKET RESERVATION ");
            System.out.println("==============================");
            System.out.println("1. Add Passenger");
            System.out.println("2. Add Flight");
            System.out.println("3. Create Reservation");
            System.out.println("4. Search Reservation");
            System.out.println("5. Update Reservation Seat");
            System.out.println("6. Delete Reservation");
            System.out.println("7. Undo Delete");
            System.out.println("8. View All Reservations");
            System.out.println("9. View All Passengers");
            System.out.println("10. Print All Flights");
            System.out.println("11. Delete Flight");
            System.out.println("12. Delete Passenger");
            System.out.println("13. View Deleted Reservations");
            System.out.println("14. Search Deleted Reservations by TicketID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 0) {
                System.out.println("Exiting... Goodbye!");
                break;
            }

            switch (choice) {

                case 1:  // ADD PASSENGER

                    System.out.print("Enter Passenger ID: ");
                    String pid = input.nextLine();

                    System.out.print("Enter Name: ");
                    String pname = input.nextLine();

                    System.out.print("Enter Phone: ");
                    String pphone = input.nextLine();

                    System.out.print("Enter Email: ");
                    String pemail = input.nextLine();

                    Passenger p = new Passenger(pid, pname, pphone, pemail);
                    system.getPassengerManager().addPassenger(p);

                    System.out.println("Passenger added successfully!");
                    break;

                case 2:  // ADD FLIGHT

                    System.out.print("Enter Flight Number: ");
                    String fnum = input.nextLine();

                    System.out.print("Enter Source: ");
                    String fsource = input.nextLine();

                    System.out.print("Enter Destination: ");
                    String fdest = input.nextLine();

                    System.out.print("Enter Date: ");
                    String fdate = input.nextLine();

                    System.out.print("Enter Total Seats: ");
                    int tseats = input.nextInt();
                    input.nextLine();

                    Flight f = new Flight(fnum, fsource, fdest, fdate, tseats);
                    system.getFlightManager().addFlight(f);

                    System.out.println("Flight added successfully!");
                    break;

                case 3:  // CREATE RESERVATION

                    System.out.print("Enter Ticket ID: ");
                    String tid = input.nextLine();

                    System.out.print("Enter Passenger ID: ");
                    pid = input.nextLine();

                    System.out.print("Enter Flight Number: ");
                    fnum = input.nextLine();

                    System.out.print("Enter Seat Number: ");
                    String seat = input.nextLine();

                    system.createReservation(tid, pid, fnum, seat);
                    break;
                case 4:  // SEARCH RESERVATION

                    System.out.print("Enter Ticket ID: ");
                    tid = input.nextLine();

                    Ticket t = system.searchReservation(tid);

                    if (t != null) {
                        System.out.println("\n" + t);
                    } else {
                        System.out.println("Reservation not found!");
                    }
                    break;

                case 5:  // UPDATE SEAT

                    System.out.print("Enter Ticket ID: ");
                    tid = input.nextLine();

                    System.out.print("Enter New Seat Number: ");
                    seat = input.nextLine();

                    if (system.updateSeat(tid, seat)) {
                        System.out.println("Seat updated successfully!");
                    } else {
                        System.out.println("Ticket not found OR seat not available!");
                    }
                    break;

                case 6:  // DELETE RESERVATION

                    System.out.print("Enter Ticket ID: ");
                    tid = input.nextLine();

                    system.deleteReservation(tid);
                    break;

                case 7:  // UNDO DELETE

                    system.undoDelete();
                    break;

                case 8:  // PRINT RESERVATIONS

                    system.printAllReservations();
                    break;

                case 9:  // PRINT PASSENGERS

                    system.getPassengerManager().printAllPassengers();
                    break;

                case 10:  // PRINT FLIGHTS

                    system.getFlightManager().printAllFlights();
                    break;

                case 11:  // DELETE FLIGHT

                    System.out.print("Enter Flight Number to delete: ");
                    String fltnum = input.nextLine();

                    if (system.getFlightManager().deleteFlight(fltnum)) {
                        System.out.println("Flight deleted successfully.");
                    } else {
                        System.out.println("Flight not found.");
                    }
                    break;

                case 12:  // DELETE PASSENGER
                    System.out.print("Enter Passenger ID to delete: ");
                    String did = input.nextLine();

                    Passenger dp = system.getPassengerManager().findPassenger(did);

                    if (dp == null) {
                        System.out.println("Passenger not found!");
                        break;
                    }

                    if (system.getPassengerManager().deletePassenger(did)) {
                        System.out.println("Passenger deleted successfully!");
                    } else {
                        System.out.println("Delete failed!");
                    }
                case 13:// Display delete resesrvations
                    system.displayDeletedTickets();
                    break;
                case 14://Search for deleted resesrvations
                    System.out.print("Enter Ticket ID: ");
                    String deletedId = input.nextLine();

                    Ticket deletedTicket = system.searchDeletedTicket(deletedId);

                    if (deletedTicket != null) {
                        System.out.println("Deleted Ticket Found:");
                        System.out.println(deletedTicket);
                    } else {
                        System.out.println("Deleted Ticket not found.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();

    }
}
