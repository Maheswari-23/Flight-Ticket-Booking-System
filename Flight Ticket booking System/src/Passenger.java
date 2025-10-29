public class Passenger {
    static int passcnt=1;
    String passengerName;
    int age;
    int flightId;
    int passengerid;
    Passenger(String passengerName,int age,int flightId)
    {
        this.passengerName=passengerName;
        this.flightId=flightId;
        this.age=age;
        this.passengerid=passcnt++;
    }
}
