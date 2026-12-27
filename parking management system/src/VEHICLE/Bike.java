package VEHICLE;

public class Bike extends vehicle {
     public Bike(String owner,String vn){
        super(owner,vn);
    }
    @Override
   public String vtype()
    {
       return "bike";
    }
}
