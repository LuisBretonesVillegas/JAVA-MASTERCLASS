package preparationIntroductionToProgramingExam.exercisesLiang.section10.prioridadMedia.time10_1;

import org.w3c.dom.ls.LSOutput;

public class Main {
    public static void main(String[] args) {
        Time time1 = new Time(555550000);
        Time time2 = new Time(5, 23, 55);
        System.out.println(time1.getHour() + ":" + time1.getMinute() + ":" + time1.getSecond());
        System.out.println(time2.getHour() + ":" + time2.getMinute() + ":" + time2.getSecond());
    }
}
