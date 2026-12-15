package test;

public class MyMath {
    private final static double PI = 3.14;

     public static int Square(int number){
         return number * number;
     }
     public static  double Length(double radius){
         return 2 * PI * radius;
     }
     public static  double area(double radius){
         return PI * radius * radius;
     }
     public static  int sum (int... numbers){
         int sum = 0;
         for (int i : numbers){
             sum += i;
         }
         return sum;
     }
}
