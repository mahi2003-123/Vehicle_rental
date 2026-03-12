
public class Main {
    public static void main(String[] args) {
        Car cars[] = new Car[10];
        cars[0] = new Car(1, "BMW", 5000,Vehicle_status.Available);
        cars[1] = new Car(2, "Audi", 6000,Vehicle_status.rented);
        cars[2] = new Car(3, "Toyota", 4000,Vehicle_status.Available);
        cars[3] = new Car(4, "Benz", 7000,Vehicle_status.returne);
        cars[4] = new Car(5, "Honda", 3500,Vehicle_status.returne);
        cars[5] = new Car(6, "Hyundai", 3000,Vehicle_status.Available);
        cars[6] = new Car(7, "Kia", 3200,Vehicle_status.rented);
        cars[7] = new Car(8, "Ford", 4500,Vehicle_status.rented);
        cars[8] = new Car(9, "Tata", 2800,Vehicle_status.Available);
        cars[9] = new Car(10, "Mahindra", 2600,Vehicle_status.returne);
        System.out.println("Welcome to the car rental System");
        System.out.println("Details of Cars");
        System.out.println("ID\tNmae\tRate");
        System.out.println("--------------------------------");
        for(Car c : cars){
            System.out.println(c.getVehicle_id()+"\t"+c.getVehicle_name()+"\t\t"+c.getRate_per_day());
        }

    }
    
    
}
