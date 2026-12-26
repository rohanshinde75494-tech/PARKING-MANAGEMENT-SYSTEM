package VEHICLE;

public class ParkingManager {
    
    private ParkingSlot[] slots;

    ParkingManager(int totalslots){
        slots = new ParkingSlot[totalslots];

        for(int i=0;i<totalslots;i++)
        {
            slots[i]=new ParkingSlot(i+1);
        }
    }
       void parkvehicle(vehicle v){
            
       for(int i=0;i<slots.length;i++)
       {
           if(slots[i].isAvailable()){
             System.out.println("empty"+slots[i]);    


           }
           else{

           }
       }

       }

    
}
