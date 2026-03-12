public abstract class Vehicle {
    private int vehicle_id;
    private String vehicle_name;
    Vehicle_status status;
    private double rate_per_day;

    public Vehicle(int vehicle_id, String vehicle_name, double rate_per_day,Vehicle_status status) {
        this.vehicle_id = vehicle_id;
        this.vehicle_name = vehicle_name;
        this.rate_per_day = rate_per_day;
        this.status = status;
    }

    public int getVehicle_id() {
        return vehicle_id;
    }

    public void setVehicle_id(int vehicle_id) {
        this.vehicle_id = vehicle_id;
    }

    public String getVehicle_name() {
        return vehicle_name;
    }

    public void setVehicle_name(String vehicle_name) {
        this.vehicle_name = vehicle_name;
    }

    

    public double getRate_per_day() {
        return rate_per_day;
    }

    public void setRate_per_day(double rate_per_day) {
        this.rate_per_day = rate_per_day;
    }
    
    

    @Override
    public String toString() {
        return "Vehicle [vehicle_id=" + vehicle_id + ", vehicle_name=" + vehicle_name + ", rate_per_day=" + rate_per_day
                + "]";
    }

    public abstract void details();
    




    
}
