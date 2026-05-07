import java.util.ArrayList;

public class myList {
    public static void main(String[] args) {
        ArrayList strList = new ArrayList();
        strList.add("dheeraj");
        strList.add("niraj");
        strList.add(2, "pankaj");
        strList.add("prajjwal");
        strList.set(2, "pranshu");
        strList.remove(1);
        if (strList.contains("pranshu")) {
            System.out.println(strList.indexOf("pranshu"));
        }
        // strList.clear();
        for (int i = 0; i < strList.size(); i++) {
            System.out.println(strList.get(i));
        }

    }
}
