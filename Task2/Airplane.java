package Task2;
//Airplane.java
import java.time.LocalTime;

public class Airplane {
 // Attributes
 private String flightNumber;
 private String destination;
 private LocalTime scheduledDeparture;
 private int delayTime; // in minutes

 // Constructor
 public Airplane(String flightNumber, String destination, LocalTime scheduledDeparture) {
     this.flightNumber = flightNumber;
     this.destination = destination;
     this.scheduledDeparture = scheduledDeparture;
     this.delayTime = 0; // initially no delay
 }

 // Getters
 public String getFlightNumber() {
     return flightNumber;
 }

 public String getDestination() {
     return destination;
 }

 public LocalTime getScheduledDeparture() {
     return scheduledDeparture;
 }

 public int getDelayTime() {
     return delayTime;
 }

 // Setters
 public void setFlightNumber(String flightNumber) {
     this.flightNumber = flightNumber;
 }

 public void setDestination(String destination) {
     this.destination = destination;
 }

 public void setScheduledDeparture(LocalTime scheduledDeparture) {
     this.scheduledDeparture = scheduledDeparture;
 }

 // Method to delay the flight
 public void delay(int minutes) {
     delayTime += minutes;  // increase delay time
     scheduledDeparture = scheduledDeparture.plusMinutes(minutes); // update departure time
     System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes.");
 }

 // Method to check status
 public void checkStatus() {
     if (delayTime > 0) {
         System.out.println("Flight " + flightNumber + " to " + destination +
                            " is delayed by " + delayTime + " minutes. New departure: " + scheduledDeparture);
     } else {
         System.out.println("Flight " + flightNumber + " to " + destination +
                            " is on time. Scheduled departure: " + scheduledDeparture);
     }
 }
}
