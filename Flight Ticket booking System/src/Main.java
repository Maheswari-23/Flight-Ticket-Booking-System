import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static TicketBooker booker=new TicketBooker();
    public static void bookTicket(int flightid,int nooftickets)
    {
        Scanner scc=new Scanner(System.in);
        int tottravelamnt=0;
        int tottickets=nooftickets;
        int i=1;
     while(nooftickets>0)
     {
         System.out.println("Enter the name and age of passenger "+i+" : ");
         String name = scc.next();
         int age = scc.nextInt();
         Passenger p = new Passenger(name, age,flightid);
         booker.initialcost=booker.initialcost+200;
         tottravelamnt=booker.initialcost;
         booker.passengers.put(p.passengerid,p);
         booker.bookedList.add(p.passengerid);
         int availabletickets=booker.availableFlights.get(flightid);
         availabletickets--;
         booker.availableFlights.put(flightid,availabletickets);
         nooftickets--;
         i++;
     }
     System.out.println(tottickets+" Tickets booked Successfully");
     System.out.println("Total fare: "+tottravelamnt*tottickets);
    }
    public static void cancelTicket(int id)
    {
        if(!booker.bookedList.contains(id))
        {
            System.out.println("This passenger id is not available");
        }
        else {
            Passenger passdetails=booker.passengers.get(id);
            int curpassid=passdetails.passengerid;
            int curflightid=passdetails.flightId;
            int curavailable=booker.availableFlights.get(curflightid);
            curavailable++;
            booker.availableFlights.put(curflightid,curavailable);
            booker.initialcost-=200;
            booker.bookedList.remove(Integer.valueOf(id));
            booker.passengers.remove(passdetails.passengerid);
            
            System.out.println("Ticket with passenger id "+id+" cancelled successfully");
        }
    }
    public static void showAvailableTickets()
    {
        for(Map.Entry<Integer,Integer> e:booker.availableFlights.entrySet())
        {
            System.out.println("Available tickets in "+e.getKey()+" Flight "+e.getValue());
        }
       // System.out.println("Available Tickets "+booker.availableIndigoTickets);
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("1.Book Ticket \n 2.Cancel Ticket \n 3.Booked Tickets \n 4.Available Tickets \n 5.Exit");
        boolean bool=true;
        while(bool) {
            System.out.println("Enter your choice between 1 and 5");
            int choice=sc.nextInt();
            switch (choice) {
                case 1: {
                    System.out.println("Enter the flight id in which you want to travel");
                    int flightid=sc.nextInt();
                    if(!booker.availableFlights.containsKey(flightid))
                    {
                        System.out.println("The entered flight id is unavailable.Please enter values within 1-3");
                    }
                    else {
                        System.out.println("Enter the number of tickets you wish to book");
                        int nooftickets = sc.nextInt();
                        bookTicket(flightid, nooftickets);
                    }
                }
                break;
                case 2: {
                    System.out.println("Enter the id to cancel the ticket :");
                    int id = sc.nextInt();
                    cancelTicket(id);
                }
                break;
                case 3: {
                    //TicketBooker booker = new TicketBooker();
                    booker.showbookedTickets();
                }
                break;
                case 4: {
                    showAvailableTickets();
                }
                break;
                case 5: {
                  bool=false;
                }
            }
        }
    }
}