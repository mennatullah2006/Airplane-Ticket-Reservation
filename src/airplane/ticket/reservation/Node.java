/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

/**
 *
 * @author user
 */
public class Node {
     Ticket data;
    Node next;

    public Node(Ticket data) {
        this.data = data;
        this.next = null;
    }
}
