class A extends Thread
{
    public void run()
    {
        for(int i = 1 ; i <=5 ; i++)
        {
            try{
                Thread.sleep(400);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
            System.out.println("Hello from thread A!");
            
        }
    }
}
class B extends Thread 
{
    public void run()
    {
        for(int j = 1 ; j<=5 ; j++)
        {
            try{
                Thread.sleep(400);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
            System.out.println("Hello from thread B!");
        }
    }
}
class C extends Thread 
{
    public void run()
    {
        for(int k =1 ; k<=5 ; k++)
        {
            try{
                Thread.sleep(400);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
            System.out.println("Hello from thread C!");
        }
    }
}
public class Thread4 
{
    public static void main(String[] args )
    {
        A o1 = new A();
        B o2 = new B();
        C o3 = new C();

        
        o1.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Maximum priority for A : "+o1.getPriority());
        o1.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Minimum priority fro A : "+o1.getPriority());

        o2.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Maximun priority for B : "+o2.getPriority());
        o2.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Minimum priority for B : "+o2.getPriority());

        o3.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Maximum priority for C : "+o3.getPriority());
        o3.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Minimum priority for C : "+o3.getPriority());


        o1.start();
        o2.start();
        o3.start();
    }
}