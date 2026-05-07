import java.util.Queue;
import java.util.LinkedList;

public class myQueue {
    public static void main(String[] args) {

        Queue<String> names = new LinkedList<>();

        names.add("dheeraj");
        names.add("niraj");
        names.add("pankaj");

        System.out.println("Elements in queue");
        for (String i : names) {
            System.out.println(i);
        }

        String removed = names.poll();
        System.out.println("Removed element is " + removed);

        System.out.println("Queue after removal");
        for (String i : names) {
            System.out.println(i);
        }
    }
}
