package preparationIntroductionToProgramingExam.exercisesLiang.section10.prioridadMedia.time10_1;

public class Time {

    private int hour, minute, second;

    //para sacar el tiempo local siempre se hace así
    //=============================
    public Time() {
        this(System.currentTimeMillis());
    }

    public Time(long elapsedTime) {
        setTime(elapsedTime);
    }

    public void setTime(long elapsedTime) {
        long totalSeconds = elapsedTime / 1000;
        second = (int) (totalSeconds % 60);

        long totalMinutes = totalSeconds / 60;
        minute = (int) (totalMinutes % 60);

        long totalHours = totalMinutes / 60;
        hour = (int) (totalHours % 24);
    }

//==============================

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }


}
