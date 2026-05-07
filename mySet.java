import java.util.HashSet;
import java.util.Set;

public class mySet {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();
        names.add("dheeraj");
        names.add("niraj");
        names.add("pankaj");

        for (String i : names) {
            System.out.println(i);
        }
    }
}
