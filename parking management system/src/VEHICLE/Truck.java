package VEHICLE;

public class Truck extends vehicle {
    public Truck(String owner,String vno){
        super(owner,vno);
    }
    @Override
        public String vtype(){
            return "trucks";
        }
}
