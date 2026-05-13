/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airplane.ticket.reservation;

/**
 *
 * @author user
 */
public class Passenger {

    private String passengerId;
    private String name;
    private String phone;
    private String email;

    public Passenger(String passengerId, String name, String phone, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Passenger ID: " + passengerId
                + ", Name: " + name
                + ", Phone: " + phone
                + ", Email: " + email;
    }
}
