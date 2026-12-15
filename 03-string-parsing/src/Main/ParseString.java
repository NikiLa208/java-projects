package Main;

public class ParseString {
    public static void main(String[] args) {
        Man man1 = new Man();

        String s = "I am Grigory, I am 34 years old. My height is 163.12 cm. My occupation is - Driver.";

        man1.setAge(s,19 , 21);
        man1.setHeight(s,46, 53);
        man1.setName(s, 5, 12);
        man1.setOccupation(s, 76, 82);

        System.out.println(man1.getName());
        System.out.println(man1.getOccupation());
        System.out.println(man1.getAge());
        System.out.println(man1.getHeight());
    }
}
