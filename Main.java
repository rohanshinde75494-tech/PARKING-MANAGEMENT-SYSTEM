import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
       int n;
      do{
        System.out.println("1.Park vehichle");
        System.out.println("2.Remove vehicle");
        System.out.println("3.View available slots");
        System.out.println("4.view parked slots");
        System.out.println("5.Search Vehicle");
        System.out.println("6.Exit");
        
        
      
      System.out.print("Enter your choice : ");
         n=sc.nextInt();

         switch(n)
         {
            case 1 : System.out.println("park vehicle selected");
                   break;
            case 2 : System.out.println("remove vehicle selected");
            break;
            case 3 : System.out.println("View available slots selected");
            break;
            case 4 : System.out.println("view parked slots selected");
            break;
            case 5 : System.out.println("search vehicle selected ");
            break;
            case 6 : System.out.println("Exit selected");
            break;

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
