package main;

public class CatFamily {
    private int ears;
    private int legs;
    private boolean BigClaws;

    public void setEars(int ears) {
        this.ears = ears;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public void setBigClaws(boolean bigClaws) {
        BigClaws = bigClaws;
    }

    public CatFamily(){
        ears = 2;
        legs = 4;
        BigClaws = true;
    }

    public CatFamily(int ears, int legs, boolean bigClaws) {
        this.ears = ears;
        this.legs = legs;
        BigClaws = bigClaws;
    }

    public void showInfo(){
        System.out.println("Legs: " + legs + " Ears: " + ears + " Claws " + BigClaws);
    }
    public void eat(){
        System.out.println("Eating ");
    }
}