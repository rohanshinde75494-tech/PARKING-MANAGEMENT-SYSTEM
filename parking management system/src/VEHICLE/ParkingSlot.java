package VEHICLE;

public class ParkingSlot {
    private int slotid;
    private vehicle parkedvehicle;

  public  ParkingSlot(int slotid){
        this.slotid=slotid;
        parkedvehicle=null;

    }
  
   public boolean isAvailable() {
        return parkedvehicle == null;
    }

    public void Parkvehicle(vehicle v){
        if(isAvailable()){
            parkedvehicle=v;
            System.out.println("The vehicle is parked");
        }
        else{
            System.out.println("the space is already occupied");
        }
    }

    public void remove(){
        if(!isAvailable())
        {
            parkedvehicle=null;
            System.out.println("Vehicle is removed !");
        }
        else{
            System.out.println("the slot is already empty");
        }
    }

    
       
   // }
    public int getslotid(){
        return slotid;
    }
    public vehicle getparkedvehicle(){
        return parkedvehicle;
    }

}
