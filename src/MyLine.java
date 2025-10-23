public class MyLine {
    private MyPoint begin, end;

    public MyLine(int x1,int y1,int x2,int y2) { this.begin=new MyPoint(x1,y1); this.end=new MyPoint(x2,y2); }
    public MyLine(MyPoint begin, MyPoint end) { this.begin = begin; this.end = end; }

    public MyPoint getBegin(){ return begin; }
    public MyPoint getEnd(){ return end; }
    public void setBegin(MyPoint b){ this.begin = b; }
    public void setEnd(MyPoint e){ this.end = e; }

    public int getBeginX(){ return begin.getX(); }
    public int getBeginY(){ return begin.getY(); }
    public int getEndX(){ return end.getX(); }
    public int getEndY(){ return end.getY(); }
    public void setBeginXY(int x,int y){ begin.setXY(x,y); }
    public void setEndXY(int x,int y){ end.setXY(x,y); }

    public double getLength(){ return begin.distance(end); }
    public double getGradient(){ return Math.atan2(end.getY()-begin.getY(), end.getX()-begin.getX()); }

    @Override public String toString(){ return "MyLine[begin=" + begin + ",end=" + end + "]"; }
}
