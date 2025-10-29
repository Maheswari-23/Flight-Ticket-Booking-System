import java.util.*;
public class TicketBooker {
    static HashMap<Integer,Integer> availableFlights=new HashMap<>();
    static{
        availableFlights.put(1, 50);
        availableFlights.put(2, 50);
        availableFlights.put(3, 50);
    }
    static Map<Integer,Passenger> passengers=new HashMap<>();
    static List<Integer> bookedList =new ArrayList<>();
    static int initialcost=5000;
    public void showbookedTickets()
    {
        if(passengers.isEmpty())
        {
            System.out.println("No tickets booked!!");
            return;
        }
        else {
            for (Passenger p : passengers.values()) {
                System.out.println("Passenger Name :" + p.passengerName);
                System.out.println("Passenger Age :" + p.age);
                System.out.println("Passenger's Flight Id :" + p.flightId);
                System.out.println("-------------------");
            }
        }
    }
}
