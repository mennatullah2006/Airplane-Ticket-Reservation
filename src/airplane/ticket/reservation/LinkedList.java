/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

/**
 *
 * @author user
 */
public class LinkedList {
  
    private Node head;

    public LinkedList() {
        head = null;
    }

    public void add(Ticket ticket) {
        Node newNode = new Node(ticket);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public Ticket search(String ticketId) {
        Node current = head;

        while (current != null) {
            if (current.data.getTicketId().equals(ticketId)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public Ticket delete(String ticketId) {
        if (head == null) {
            return null;
        }

        
        if (head.data.getTicketId().equals(ticketId)) {
            Ticket deleted = head.data;
            head = head.next;
            return deleted;
        }

        Node current = head;
        Node previous = null;

        while (current != null && 
               !current.data.getTicketId().equals(ticketId)) {
            previous = current;
            current = current.next;
        }

        if (current == null) {
            return null;
        }

        previous.next = current.next;
        return current.data;
    }

    public boolean update(String ticketId, String newSeat) {
        Ticket ticket = search(ticketId);

        if (ticket != null) {
            ticket.setSeatNumber(newSeat);
            return true;
        }
        return false;
    }

    public void printAll() {
        if (head == null) {
            System.out.println("No reservations found.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println("----------------------------");
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("----------------------------");
    }
    public Node getHead() {
    return head;
}
}
