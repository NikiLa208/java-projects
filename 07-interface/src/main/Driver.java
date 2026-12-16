package main;

public class Driver extends Worker implements CanDrive{
    public Driver(String name) {
        super(name);
    }
    public void drive(){
        System.out.println("Driving");
    }
}
