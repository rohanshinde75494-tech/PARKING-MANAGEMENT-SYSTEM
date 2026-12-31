import java.util.Scanner;
import VEHICLE.*;
public class Main {
   

    public static void main(String[] args) throws Exception 
    {
        Scanner sc=new Scanner(System.in);
       int n;
      
        System.out.println("1.Park vehichle");
        System.out.println("2.Remove vehicle");
        System.out.println("3.View available slots");
        System.out.println("4.view parked slots");
        System.out.println("5.Search Vehicle");
        System.out.println("6.Exit");

          ParkingManager pm=new ParkingManager(5);

        
        do{
          System.out.println("=====================================================");
          System.out.println("=====================================================");
      
      System.out.print("Enter your choice : ");
         n=sc.nextInt();
         
         switch(n)
         {
            case 1 : System.out.println("park vehicle selected");
                   break;
            case 2 : System.out.println("remove vehicle selected");
            break;
            case 3 : System.out.println("View available slots selected");
                    pm.viweslot();
            break;
            case 4 : System.out.println("view parked slots selected");
            break;
            case 5 : System.out.println("search vehicle selected ");
            break;
            case 6 : System.out.println("Exit selected");
            break;
            default : System.out.println("invalid choice !");

         }
         if(n==1){
        System.out.print("Enter Owner Name : ");
             String name=sc.next();
             System.out.print("Enter vehicle Number : ");
             String vehicleno=sc.next();
             System.out.println("1. Bike");
             System.out.println("2.car");
             System.out.println("3.truck");
             System.out.println("Select vehicle type : ");
             vehicle v=null;
             int vt=sc.nextInt();
             switch(vt){
              case 1 :  v=new Bike(name,vehicleno);
              break;
              case 2 :  v=new Car(name,vehicleno);
              break;
              case 3 : v=new Truck(name,vehicleno);
              break;
             }
                 if(v !=null)
             pm.parkvehicle(v);
      }
      if(n==2){
              System.out.print("Enter vehicle Number : ");
              String vn=sc.next();
              
        pm.removevehicle(vn);

      }
      if (n==4){
         pm.parkedslots();
      }
      if(n==5){
        System.out.print("Enter vehicle no to found : ");
        String vn=sc.next();

        pm.searchvehicle(vn);
      }
    }
      while(n!=6);
      {
          sc.close();
          System.out.println("invalid choice !!");
          System.out.println();
          System.out.println();
      }

      



      
              

       

    }
        
}
