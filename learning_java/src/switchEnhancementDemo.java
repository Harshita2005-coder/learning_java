public class switchEnhancementDemo {
    static String weekOfDay(){
        enum Day { Monday, Tuesday,Wednesday , Thursday,Friday , Saturday,Sunday,Funday}
        Day day = Day.Funday;
        return switch(day){
            case Monday,Tuesday,Wednesday,Thursday,Friday -> "WeekDay";
            case Saturday,Sunday -> "WeekEnd";
            case Funday -> " It is neither WeekDay nor WeekEnd";
        };
    }

    public static void main(String[] args) {
        String result = weekOfDay();
        System.out.println(result);
    }
}
