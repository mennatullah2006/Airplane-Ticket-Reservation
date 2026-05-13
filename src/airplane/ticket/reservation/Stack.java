/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

/**
 *
 * @author user
 */
public class Stack {

    private Ticket[] items;
    private int top;
    private int capacity;

    public Stack(int size) {
        items = new Ticket[size];
        top = -1;
        capacity = size;
    }

    public void push(Ticket ticket) {
        if (isFull()) {
            System.out.println("Undo Stack is full!");
            return;
        }
        items[++top] = ticket;
    }

    public Ticket pop() {
        if (isEmpty()) {
            System.out.println("Undo Stack is empty!");
            return null;
        }
        return items[top--];
    }

    public Ticket peek() {
        if (isEmpty()) {
            return null;
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No deleted tickets.");
            return;
        }

        System.out.println("===== Deleted Tickets (Last Deleted First) =====");

        for (int i = top; i >= 0; i--) {
            System.out.println("--------------------------------");
            System.out.println(items[i]);
        }

        System.out.println("--------------------------------");
    }

    public Ticket searchByTicketId(String ticketId) {

        if (isEmpty()) {
            return null;
        }

        for (int i = top; i >= 0; i--) {
            if (items[i].getTicketId().equals(ticketId)) {
                return items[i];
            }
        }

        return null;
    }

    public int getTop() {
        return top;
    }

    public Ticket getItem(int index) {
        return items[index];
    }
}
