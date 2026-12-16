package main;

public class Cooker extends Worker implements CanCook{
    public Cooker(String name) {
        super(name);
    }
    public void Cook(){
        System.out.println("Cooks");
    }

}