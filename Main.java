import java.util.Scanner;
import VEHICLE.*;
public class Main {
    public static void main(String[] args) throws Exception {
    //     Scanner sc=new Scanner(System.in);
    //    int n;
    //   do{
    //     System.out.println("1.Park vehichle");
    //     System.out.println("2.Remove vehicle");
    //     System.out.println("3.View available slots");
    //     System.out.println("4.view parked slots");
    //     System.out.println("5.Search Vehicle");
    //     System.out.println("6.Exit");
        
        
      
    //   System.out.print("Enter your choice : ");
    //      n=sc.nextInt();

    //      switch(n)
    //      {
    //         case 1 : System.out.println("park vehicle selected");
    //                break;
    //         case 2 : System.out.println("remove vehicle selected");
    //         break;
    //         case 3 : System.out.println("View available slots selected");
    //         break;
    //         case 4 : System.out.println("view parked slots selected");
    //         break;
    //         case 5 : System.out.println("search vehicle selected ");
    //         break;
    //         case 6 : System.out.println("Exit selected");
    //         break;

    //      }
    //   }
    //   while(n!=6);
    //   {
    //       sc.close();
    //       System.out.println("invalid choice !!");
    //       System.out.println();
    //       System.out.println();
    //   }
               // ParkingSlot s1=new ParkingSlot(1);
                vehicle v1=new Bike("rohan","101");
                vehicle v2=new Car("mohan","102");
                 vehicle v3=new Truck("sham","103");
                // v1.display();
                //  v2.display();
                // v3.display();
              //  s1.isempty(v2);
             //  s1.displayslot();
              //  s1.remove();
             //   s1.displayslot();
         ParkingManager pm=new ParkingManager(5);

         pm.parkvehicle(v1);
         pm.parkvehicle(v2);
         pm.parkvehicle(v3);
         pm.displayslot();
         

       


    }
}
