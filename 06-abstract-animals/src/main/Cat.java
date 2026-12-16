package main;

public class Cat extends Animal{
    @Override
    public void eat(){
        System.out.println("Whiskas");
    }
    public void run(){
        System.out.println("Cat running");
    }
}
