public class myEnum {
    enum Day {
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY
    }

    public static void main(String[] args) {

        Day today = Day.MONDAY;
        System.out.println("Today is " + today);
        switch (today) {
            case MONDAY:
                System.out.println("Start of the week");
                break;
            case FRIDAY:
                System.out.println("Weekend is near");
                break;
            case SUNDAY:
                System.out.println("Holiday");
                break;
            default:
                System.out.println("Normal day");
        }
        System.out.println("All days of week");
        for (Day d : Day.values()) {
            System.out.println(d);
        }
    }
}
