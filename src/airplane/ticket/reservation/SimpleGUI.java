/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
/**
 *
 * @author user
 */
public class SimpleGUI extends JFrame {
  private ReservationSystem system;

    public SimpleGUI() {

        system = new ReservationSystem();

        setTitle("Airplane Ticket Reservation System");
        setSize(480, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(17, 1, 10, 10));
        panel.setBackground(new Color(220, 230, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        Font btnFont = new Font("Arial", Font.BOLD, 14);

        JButton btnAddPassenger    = makeButton("1. Add Passenger", btnFont);
        JButton btnAddFlight       = makeButton("2. Add Flight", btnFont);
        JButton btnCreateRes       = makeButton("3. Create Reservation", btnFont);
        JButton btnSearchRes       = makeButton("4. Search Reservation", btnFont);
        JButton btnUpdateSeat      = makeButton("5. Update Reservation Seat", btnFont);
        JButton btnDeleteRes       = makeButton("6. Delete Reservation", btnFont);
        JButton btnUndo            = makeButton("7. Undo Delete", btnFont);
        JButton btnPrintRes        = makeButton("8. Print All Reservations", btnFont);
        JButton btnPrintPassengers = makeButton("9. Print All Passengers", btnFont);
        JButton btnPrintFlights    = makeButton("10. Print All Flights", btnFont);
        JButton btnDeleteFlight    = makeButton("11. Delete Flight", btnFont);
        JButton btnDeletePassenger = makeButton("12. Delete Passenger", btnFont);

        // NEW FEATURES
        JButton btnViewDeleted     = makeButton("13. View Deleted Tickets", btnFont);
        JButton btnSearchDeleted   = makeButton("14. Search Deleted Ticket", btnFont);

        JButton btnExit            = makeButton("Exit", btnFont);

        panel.add(btnAddPassenger);
        panel.add(btnAddFlight);
        panel.add(btnCreateRes);
        panel.add(btnSearchRes);
        panel.add(btnUpdateSeat);
        panel.add(btnDeleteRes);
        panel.add(btnUndo);
        panel.add(btnPrintRes);
        panel.add(btnPrintPassengers);
        panel.add(btnPrintFlights);
        panel.add(btnDeleteFlight);
        panel.add(btnDeletePassenger);
        panel.add(btnViewDeleted);
        panel.add(btnSearchDeleted);
        panel.add(btnExit);

        add(panel);

        // ACTIONS
        btnAddPassenger.addActionListener(e -> addPassenger());
        btnAddFlight.addActionListener(e -> addFlight());
        btnCreateRes.addActionListener(e -> createReservation());
        btnSearchRes.addActionListener(e -> searchReservation());
        btnUpdateSeat.addActionListener(e -> updateSeat());
        btnDeleteRes.addActionListener(e -> deleteReservation());
        btnUndo.addActionListener(e -> system.undoDelete());
        btnPrintRes.addActionListener(e -> showReservationsWindow());
        btnPrintPassengers.addActionListener(e -> showPassengersWindow());
        btnPrintFlights.addActionListener(e -> showFlightsWindow());
        btnDeleteFlight.addActionListener(e -> deleteFlight());
        btnDeletePassenger.addActionListener(e -> deletePassenger());

        // NEW FEATURE ACTIONS
        btnViewDeleted.addActionListener(e -> viewDeletedTickets());
        btnSearchDeleted.addActionListener(e -> searchDeletedTicket());

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // ================= BUTTON STYLE =================
    private JButton makeButton(String text, Font font) {
        JButton btn = new JButton(text);
        btn.setFont(font);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.white);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.white));
        return btn;
    }

    // ================= CORE FEATURES =================

    private void addPassenger() {
        String id = JOptionPane.showInputDialog("Passenger ID:");
        if (id == null) return;

        String name = JOptionPane.showInputDialog("Name:");
        if (name == null) return;

        String phone = JOptionPane.showInputDialog("Phone:");
        if (phone == null) return;

        String email = JOptionPane.showInputDialog("Email:");
        if (email == null) return;

        system.getPassengerManager().addPassenger(
                new Passenger(id, name, phone, email));

        JOptionPane.showMessageDialog(this, "Passenger added successfully!");
    }

    private void addFlight() {
        String num = JOptionPane.showInputDialog("Flight Number:");
        if (num == null) return;

        String source = JOptionPane.showInputDialog("Source:");
        if (source == null) return;

        String dest = JOptionPane.showInputDialog("Destination:");
        if (dest == null) return;

        String date = JOptionPane.showInputDialog("Date:");
        if (date == null) return;

        int seats = Integer.parseInt(
                JOptionPane.showInputDialog("Total Seats:"));

        system.getFlightManager().addFlight(
                new Flight(num, source, dest, date, seats));

        JOptionPane.showMessageDialog(this, "Flight added successfully!");
    }

    private void createReservation() {
        boolean ok = system.createReservation(
                JOptionPane.showInputDialog("Ticket ID:"),
                JOptionPane.showInputDialog("Passenger ID:"),
                JOptionPane.showInputDialog("Flight Number:"),
                JOptionPane.showInputDialog("Seat Number:")
        );

        if (ok)
            JOptionPane.showMessageDialog(this, "Reservation created!");
    }

    private void searchReservation() {
        Ticket t = system.searchReservation(
                JOptionPane.showInputDialog("Ticket ID:"));

        JOptionPane.showMessageDialog(this,
                (t == null) ? "Reservation not found!" : t.toString());
    }

    private void updateSeat() {
        boolean ok = system.updateSeat(
                JOptionPane.showInputDialog("Ticket ID:"),
                JOptionPane.showInputDialog("New Seat Number:")
        );

        JOptionPane.showMessageDialog(this,
                ok ? "Seat updated!" : "Ticket not found!");
    }

    private void deleteReservation() {
        system.deleteReservation(
                JOptionPane.showInputDialog("Ticket ID:"));
    }

    private void deleteFlight() {
        String num = JOptionPane.showInputDialog("Flight Number:");
        if (system.getFlightManager().deleteFlight(num))
            JOptionPane.showMessageDialog(this, "Flight deleted.");
        else
            JOptionPane.showMessageDialog(this, "Flight not found!");
    }

    private void deletePassenger() {
        String pid = JOptionPane.showInputDialog("Passenger ID:");
        if (system.getPassengerManager().deletePassenger(pid))
            JOptionPane.showMessageDialog(this, "Passenger deleted.");
        else
            JOptionPane.showMessageDialog(this, "Passenger not found!");
    }

    // ================= DISPLAY WINDOWS =================

    private void showReservationsWindow() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Ticket ID", "Passenger", "Flight", "Seat"}, 0);

        Node current = system.getReservations().getHead();
        while (current != null) {
            Ticket t = current.data;
            model.addRow(new Object[]{
                    t.getTicketId(),
                    t.getPassenger().getName(),
                    t.getFlight().getFlightNumber(),
                    t.getSeatNumber()
            });
            current = current.next;
        }

        showTableWindow("Reservations", new JTable(model));
    }

    private void showPassengersWindow() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Name", "Phone", "Email"}, 0);

        for (Passenger p : system.getPassengerManager().getPassengers()) {
            model.addRow(new Object[]{
                    p.getPassengerId(), p.getName(),
                    p.getPhone(), p.getEmail()
            });
        }

        showTableWindow("Passengers", new JTable(model));
    }

    private void showFlightsWindow() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Flight", "From", "To", "Date", "Seats"}, 0);

        for (Flight f : system.getFlightManager().getFlights()) {
            model.addRow(new Object[]{
                    f.getFlightNumber(),
                    f.getSource(),
                    f.getDestination(),
                    f.getDate(),
                    f.getAvailableSeats() + "/" + f.getTotalSeats()
            });
        }

        showTableWindow("Flights", new JTable(model));
    }

    // ================= FEATURE 13 =================
    private void viewDeletedTickets() {
        Stack undo = system.getUndoStack();

        if (undo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No deleted tickets.");
            return;
        }

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Ticket ID", "Passenger", "Flight", "Seat"}, 0);

        for (int i = undo.getTop(); i >= 0; i--) {
            Ticket t = undo.getItem(i);
            model.addRow(new Object[]{
                    t.getTicketId(),
                    t.getPassenger().getName(),
                    t.getFlight().getFlightNumber(),
                    t.getSeatNumber()
            });
        }

        showTableWindow("Deleted Tickets (LIFO)", new JTable(model));
    }

    // ================= FEATURE 14 =================
    private void searchDeletedTicket() {
        String tid = JOptionPane.showInputDialog("Deleted Ticket ID:");
        if (tid == null) return;

        Ticket t = system.searchDeletedTicket(tid);

        JOptionPane.showMessageDialog(this,
                (t == null) ? "Deleted ticket not found!" : t.toString());
    }

    private void showTableWindow(String title, JTable table) {
        JFrame frame = new JFrame(title);
        frame.setSize(650, 400);
        frame.setLocationRelativeTo(null);
        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

}

   
