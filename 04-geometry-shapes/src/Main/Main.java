package Main;

public class Main {
    public static void main(String[] args) {
        Figure chto = new Figure(5, 5);
        System.out.println(chto.S());
        Rectangle acto = new Rectangle(5, 7.05);
        System.out.println(acto.S());
        Triangle abc = new Triangle();
        System.out.println(abc.S());
    }
}
