package Main;

public class Rectangle extends Figure {
    public Rectangle(double a, double b) {
        super(a, b);
    }

    @Override
    public double S(){
        return getA() * getB();
    }
}
