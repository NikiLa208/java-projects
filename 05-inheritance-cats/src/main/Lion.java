package main;

public class Lion extends  CatFamily{
    public Lion(){
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println("zebra");
    }
}