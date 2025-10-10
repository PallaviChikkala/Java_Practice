class Name extends Thread
{
    public void run()
    {
        for(int i = 1; i<=5; i++)
        {
            System.out.println("Pallavi");
             try 
           { 
            Thread.sleep(500);
           }
           catch(InterruptedException e) 
           {
            e.printStackTrace();
           }
        }
    }
}
class Number extends Thread
{
    public void run()
    {
        for(int i = 1; i<6 ; i++)
        {
            System.out.println(i);
           try 
           { 
            Thread.sleep(500);
           }
           catch(InterruptedException e) 
           {
            e.printStackTrace();
           }
        }
    }
}
public class Thread3
{
    public static void main(String[] args )
    {
        Name n = new Name();
        Number nu = new Number();

        n.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Maximum priority for name : " +n.getPriority());
        n.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Minimum priority for name : "+n.getPriority());

        nu.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Maximum priority for number : " +nu.getPriority());
        nu.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Maximum priority for number : " +nu.getPriority());

        n.start();
        nu.start();
    }
}