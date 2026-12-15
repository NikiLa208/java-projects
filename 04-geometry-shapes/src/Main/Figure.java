package Main;

public class Figure {
    private double a;
    private double b;

    public Figure(){
        a=5;
        b=5;
    }
    public Figure(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public final double getA() {
        return a;
    }

    public final double getB() {
        return b;
    }


    public double S(){
        return a * a;
    }
}
