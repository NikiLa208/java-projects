package main;

public class Dog extends  Animal{
    @Override
    public void eat(){
        System.out.println("Dogfood");
    }

    public void run(){
        System.out.println("Dog is running");
    }
}
