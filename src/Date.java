public class Date {
    private int day, month, year;
    private static final int[] DIM = {31,28,31,30,31,30,31,31,30,31,30,31};

    public Date(int day, int month, int year) {
        if (!isValid(day, month, year)) throw new IllegalArgumentException("Invalid date");
        this.day = day; this.month = month; this.year = year;
    }
    public void setDate(int day, int month, int year) {
        if (!isValid(day, month, year)) throw new IllegalArgumentException("Invalid date");
        this.day = day; this.month = month; this.year = year;
    }
    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }
    public void setDay(int d) { if (!isValid(d, month, year)) throw new IllegalArgumentException(); this.day = d; }
    public void setMonth(int m){ if (!isValid(day, m, year)) throw new IllegalArgumentException(); this.month = m; }
    public void setYear(int y) { if (!isValid(day, month, y)) throw new IllegalArgumentException(); this.year = y; }

    private static boolean isLeap(int y){ return (y%400==0) || (y%4==0 && y%100!=0); }
    private static int daysInMonth(int m,int y){
        return m==2 ? (isLeap(y)?29:28) : DIM[m-1];
    }
    private static boolean isValid(int d,int m,int y){
        return y>=1 && m>=1 && m<=12 && d>=1 && d<=daysInMonth(m,y);
    }
    @Override public String toString() { return String.format("%02d/%02d/%04d", day, month, year); }
}
