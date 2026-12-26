package VEHICLE;

public class ParkingManager {
    
    private ParkingSlot[] slots;

    public ParkingManager(int totalslots){
        slots = new ParkingSlot[totalslots];

        

        for(int i=0;i<totalslots;i++)
        {
            slots[i]=new ParkingSlot(i+1);
        }
    }
//            parkvehicle
             public void parkvehicle(vehicle v){
                for(int i=0;i<slots.length;i++){
                if(slots[i].isAvailable()){
                    slots[i].Parkvehicle(v);
                      System.out.println("the vehicle is parked in slot"+slots[i].getslotid());
                      return;
                }
            
                

                }
                System.out.println("There is no parking slot Available !");
             }


      public void displayslot(){
            
       for(int i=0;i<slots.length;i++)
       {
           if(slots[i].isAvailable()){
             System.out.println("empty"+slots[i]);    


           }
           else{
            System.out.println("empty");
           }
        
       }

      

       }
        public void removecehicle(String vno){
                   
            for(int i=0;i<slots.length;i++){
            if(!slots[i].isAvailable()&&slots[i].getparkedvehicle().getVehicleNumber().equalsIgnoreCase(vno)){

                slots[i].remove();


            }
        }


        }



 }

    

