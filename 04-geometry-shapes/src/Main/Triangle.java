package Main;

public class Triangle extends Figure{
    @Override
    public double S(){
        return 0.5 * getA() *getB() * 0.866;
    }
}