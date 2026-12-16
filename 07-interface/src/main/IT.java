package main;

public class IT extends  Worker implements CanCode{
    public IT(String name) {
        super(name);
    }
    public void code(){
        System.out.println("Coding");
    }

}