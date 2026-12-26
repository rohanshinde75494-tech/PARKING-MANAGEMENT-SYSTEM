package VEHICLE;

public class Car extends vehicle {
     public Car(String owner,String vno)
    {
        super(owner,vno);
    }
    @Override
    public String vtype()
    {
        return "car";
    }
}
