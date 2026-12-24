package VEHICLE;

public abstract class vehicle {
    
      String ownername;
      String vno;
     public abstract String vtype();
      vehicle(String ownername,String vno){
        this.ownername=ownername;
        this.vno=vno;
      }
       public String getVehicleNumber() {
        return vno;
    }

    public String getOwnerName() {
        return ownername;
    }
      public void display()
      {
        System.out.println("OWNER name"+ownername);
        System.out.println("Vehicle number : "+vno);
        System.out.println("Vehicle type : "+vtype());
      }


}
class bike extends vehicle{

    
    
    String vtype()
    {
        System.out.println("bike");
    }


}