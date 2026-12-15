package main;
import Box.Box;
import test.Man;
import test.MyMath;

public class Main {
    public static void main(String[] args) {
        double length = MyMath.Length(10);
        System.out.println(length);
        double area = MyMath.area(10);
        System.out.println(area);
    }
}