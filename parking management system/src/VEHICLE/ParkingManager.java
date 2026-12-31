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
//       ------------>>PARK VEHICLE<-------------------------
             public void parkvehicle(vehicle v){
                for(int i=0;i<slots.length;i++){
                if(slots[i].isAvailable()){
                    slots[i].Parkvehicle(v);
                      System.out.println("the vehicle is parked in slot : "+slots[i].getslotid());
                      return;
                }
            
                

                }
                System.out.println("There is no parking slot Available !");
             }

//----------------->>VIEW SLOTS<<----------------------------------
      public void viweslot(){
            
       for(int i=0;i<slots.length;i++)
       {
        boolean found =false;
           if(slots[i].isAvailable()){
             System.out.println("empty"+slots[i].getslotid());    

                 found =true;
           }
           if(!found){
            System.out.println("No parking Slots Available");
           }
        
       }

      
//--------------------------->>REMOVE VEHICLE<<------------------------------------------
       }
        public void removevehicle(String vno){
                   
            for(int i=0;i<slots.length;i++){
            if(!slots[i].isAvailable()&&slots[i].getparkedvehicle().getVehicleNumber().equalsIgnoreCase(vno)){

                slots[i].remove();


            }
        }

//-------------------->>PARKED SLOTS<<------------------------------
        }
        public void parkedslots(){
            System.out.println("PARKED SLOTS ARE ");
            boolean found =false;
            for(int i=0;i<slots.length;i++){
                if(!slots[i].isAvailable())
                {
                    System.out.println("The slot id is : "+slots[i].getslotid());
                    slots[i].getparkedvehicle().display();
                    found=true;
                    
                }
            }
            if(!found){
                System.out.println("There are no parked slots");
            }


        }
//--------------------------->>SEARCH VEHICLE<<------------------------------
        public void searchvehicle(String vnumber){
               boolean found=true;
            for(int i=0;i<slots.length;i++)
            {
                if(!slots[i].isAvailable()&&slots[i].getparkedvehicle().getVehicleNumber().equalsIgnoreCase(vnumber)){
                   
                  System.out.println("Vehicle found ");
                  System.out.println("Parking Slot : "+slots[i].getslotid());
                    slots[i].getparkedvehicle().display();
                        found=false;
                    break;
                }
            }
            if(found){
                System.out.println("The vehicle is not found ");
            }


        }
                


 }

    

