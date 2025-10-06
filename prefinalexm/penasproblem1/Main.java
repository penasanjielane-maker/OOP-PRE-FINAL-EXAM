/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penasproblem1;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args){
        Engine carEngine = new Engine(150, "Petrol");
        Engine truckEngine = new Engine(400, "Diesel");
        
        Car car = new Car(4, "Toyota", "Corolla", 2022);
        car.setEngine(carEngine);
        
        Truck truck = new Truck(5000, "Volvo", "FH16", 2023);
        truck.setTruck(truckEngine);
        
        System.out.println("===Vehicle Info===");
        System.out.println(car);
        System.out.println(truck);
        
        System.out.println("\n=== Engine Actions ===");
        car.start_engine();
        car.stop_engine();
        
        truck.start_engine();
        truck.stop_engine();
    }
}
