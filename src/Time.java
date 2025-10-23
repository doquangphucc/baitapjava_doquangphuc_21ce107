public class Time {
    private int hour, minute, second;

    public Time(int hour, int minute, int second) { setTime(hour, minute, second); }
    public void setTime(int hour, int minute, int second) {
        if (hour<0||hour>23||minute<0||minute>59||second<0||second>59)
            throw new IllegalArgumentException("Invalid time");
        this.hour=hour; this.minute=minute; this.second=second;
    }
    public int getHour(){ return hour; }
    public int getMinute(){ return minute; }
    public int getSecond(){ return second; }
    public void setHour(int h){ setTime(h, minute, second); }
    public void setMinute(int m){ setTime(hour, m, second); }
    public void setSecond(int s){ setTime(hour, minute, s); }

    public Time nextSecond(){
        int s=second+1, m=minute, h=hour;
        if (s==60){ s=0; m++; if (m==60){ m=0; h=(h+1)%24; } }
        setTime(h,m,s); return this;
    }
    public Time previousSecond(){
        int s=second-1, m=minute, h=hour;
        if (s==-1){ s=59; m--; if (m==-1){ m=59; h=(h+23)%24; } }
        setTime(h,m,s); return this;
    }
    @Override public String toString(){ return String.format("%02d:%02d:%02d", hour, minute, second); }
}
