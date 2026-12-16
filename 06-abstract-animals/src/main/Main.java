package main;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        Dog dog2 = new Dog();
        Dog dog3 = new Dog();
        Dog dog4 = new Dog();
        Cat cat1 = new Cat();
        Cat cat2 = new Cat();
        Cat cat3 = new Cat();
        Cat cat4 = new Cat();
    ArrayList<Animal> animals = new ArrayList<>();
    animals.add(dog1);
    animals.add(dog2);
    animals.add(dog3);
    animals.add(dog4);
    animals.add(cat1);
    animals.add(cat2);
    animals.add(cat3);
    animals.add(cat4);
    Bird bird1 = new Bird();
    Fish fish1 = new Fish();
    animals.add(fish1);
    animals.add(bird1);


    for(Animal a: animals){
        a.eat();
    }
    }
}