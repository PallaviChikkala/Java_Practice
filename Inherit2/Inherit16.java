import java.util.Scanner;
class Store
{
    String StoreName;
    Store(String StoreName)
    {
        this.StoreName = StoreName;
    }
    void display()
    {
        System.out.println("Store name : "+StoreName);
    }
}
class Product extends Store
{
    String productName;
    double price;
    Product(String StoreName, String productName, double price)
    {
        super(StoreName);
        this.productName = productName;
        this.price = price;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Product Name : "+productName+"\nPrice : "+price+"\trupees only");
    }
}
class Order extends Product
{
    String customerName;
    int quantity;
    Order(String StoreName, String productName, double price, String customerName, int quantity)
    {
        super(StoreName, productName, price);
        this.customerName = customerName;
        this.quantity = quantity;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Customer Name : "+customerName+"\nQuantity : "+quantity+"\nTotal cost : "+price*quantity);
    }
}
class Shipment extends Order
{
    double ShipmentID;
    String deliveryDate;
    Shipment(String StoreName, String productName, double price, String customerName, int quantity, double ShipmentID, String deliveryDate)
    {
        super(StoreName, productName, price, customerName, quantity);
        this.ShipmentID = ShipmentID;
        this.deliveryDate = deliveryDate;
    }
    @Override
    void display()
    {
        super.display();
        System.out.println("Shipment ID : "+ShipmentID+"\nDelivery date : "+deliveryDate);
    }
}
public class Inherit16
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Shipment obj = new Shipment(null, null, 0, null, 0, 0, null);

        System.out.println("Enter store name : ");
        obj.StoreName = sc.nextLine();
        System.out.println("Enter Product name : ");
        obj.productName = sc.nextLine();
        System.out.println("Enter price : ");
        obj.price = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter Customer Name : ");
        obj.customerName = sc.nextLine();
        System.out.println("Enter quantity : ");
        obj.quantity = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Shipment ID : ");
        obj.ShipmentID = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter delivery date : ");
        obj.deliveryDate = sc.nextLine();

        System.out.println("----Shipment Details----");
        obj.display();

        sc.close();
    }
}