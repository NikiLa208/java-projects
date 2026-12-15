package Main;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

public class main {
    public static void main(String[] args) {
        TreeSet<Integer> names = new TreeSet<>();
        names.add(2);
        names.add(1);
        names.add(20);
        names.add(0);
        names.add(12);
        for(int  name : names){
            System.out.println(names);
        }
    }
}
