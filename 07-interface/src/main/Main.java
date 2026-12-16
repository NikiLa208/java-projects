package main;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        IT coder1 = new IT("Vasa");
        IT coder2 = new IT("Gabriel");
        IT coder3 = new IT("Jakob");
        Driver drive1 = new Driver("Ivan");
        Driver drive2 = new Driver("Taras");
        Driver drive3 = new Driver("Ugugag");
        Cooker cook1 = new Cooker("Michal");
        Cooker cook2 = new Cooker("Pavel");
        Cooker cook3 = new Cooker("Lecha");

        ArrayList<IT> coders = new ArrayList<IT>();
        coders.add(coder1);
        coders.add(coder2);
        coders.add(coder3);

        for (IT coder : coders){
            coder.voice();
            coder.code();
        }

        ArrayList<Driver> drivers = new ArrayList<>();
        drivers.add(drive1);
        drivers.add(drive2);
        drivers.add(drive3);

        for (Driver job: drivers){
            job.voice();
            job.drive();
        }
        ArrayList<Cooker> cookers = new ArrayList<>();
        cookers.add(cook1);
        cookers.add(cook2);
        cookers.add(cook3);
        for (Cooker coocks: cookers){
            coocks.voice();
            coocks.Cook();
        }
    }
}