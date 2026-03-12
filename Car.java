public class Car extends Vehicle implements Rentable {
    public Car(int car_id,String car_name,double rate_per_day,Vehicle_status status){
        super(car_id,car_name,rate_per_day,status);
    }

    public void Available(){
        status = Vehicle_status.Available;
        System.out.println("Vehicle is Availbale");
    }


    public void returned(){
        status = Vehicle_status.returne;
        System.out.println("Vehicle is returned");
    }
    public void details(){
        System.out.println(" ");
    }


        

        
    
    
}
