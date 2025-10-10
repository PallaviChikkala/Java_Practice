class AirLine
{
    String AirLineName;

    AirLine(String AirlineName)
    {
        this.AirLineName = AirlineName;
    }

    void display()
    {
        System.out.println("AirLine Name : "+AirLineName);
    }
}
class Flight extends AirLine
{
    String flightNumber,destination;

    Flight(String AirLineName, String flightNumber, String destination)
    {
        super(AirLineName);
        this.flightNumber = flightNumber;
        this.destination = destination;
    }

    @Override
    void display()
    {
        super.display();
        System.out.println("Flight Number : "+flightNumber+"\nDestination : "+destination);
    }
}
class Passenger extends Flight
{
    String passengerName,seatType;
    int seatNumber;

    Passenger(String AirLineName, String flightNumber, String destination, String passengerName, String seatType, int seatNumber)
    {
        super(AirLineName, flightNumber, destination);
        this.passengerName = passengerName;
        this.seatType = seatType;
        this.seatNumber = seatNumber;
    }

    @Override
    void display()
    {
        super.display();
        System.out.println("Passenger Name : "+passengerName+"\nSeat Type : "+seatType+"\nSeat Number : "+seatNumber);
    }
}
public class Inherit15
{
    public static void main(String[] args)
    {
        Passenger obj = new Passenger("Indigo","A65", "Rajahmundry", "Pallavi","Window", 5);
        obj.display();
    }
}