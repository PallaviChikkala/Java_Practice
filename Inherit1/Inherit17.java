import java.util.Scanner;
class SpaceAgency
{
    String agencyName;
    SpaceAgency(String agencyName)
    {
        this.agencyName = agencyName;
    }
    void display()
    {
        System.out.println("Agency name : "+agencyName);
    }
}
class Rocket extends SpaceAgency
{
    String rocketName;
    int launchYear;

    Rocket(String agencyName, String rocketName, int launchYear)
    {
        super(agencyName);
        this.rocketName = rocketName;
        this.launchYear = launchYear;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Rocket name : "+rocketName+"\nLaunch year : "+launchYear);
    }
}
class Mission extends Rocket
{
    String missionName, destination;
    int durationDays;
    Mission(String agencyName, String rocketName, int launchYear, String missionName, String destination, int durationDays)
    {
        super(agencyName, rocketName, launchYear);
        this.missionName = missionName;
        this.durationDays = durationDays;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Mission name : "+missionName+"\nDuration days : "+durationDays);
    }
}
class Astronaut extends Mission
{
    String astronautName,role;
    Astronaut(String agencyName, String rocketName, int launchYear, String missionName, String destination, int durationDays, String astronautName, String role)
    {
        super(agencyName, rocketName, launchYear, missionName, destination, durationDays);
        this.astronautName = astronautName;
        this.role = role;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Astronaut name : "+astronautName+"\nRole : "+role);
    }
}
public class Inherit17
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Astronaut o = new Astronaut(null, null, 0, null, null, 0, null, null);
        System.out.println("Enter Agency Name : ");
        o.agencyName = sc.nextLine();
        System.out.println("Enter rocket name : ");
        o.rocketName = sc.nextLine();
        System.out.println("Enter launch year : ");
        o.launchYear = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter mission name : ");
        o.missionName = sc.nextLine();
        System.out.println("Enter destination : ");
        o.destination = sc.nextLine();
        System.out.println("Enter duration days : ");
        o.durationDays = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Astronaut name : ");
        o.astronautName = sc.nextLine();
        System.out.println("Enter the role : ");
        o.role = sc.nextLine();

        System.out.println("Space Mission Control System");
        o.display();

        sc.close();
    }
}