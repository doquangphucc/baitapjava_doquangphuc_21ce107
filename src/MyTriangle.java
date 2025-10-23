public class MyTriangle {
    private MyPoint v1, v2, v3;

    public MyTriangle(int x1,int y1,int x2,int y2,int x3,int y3){
        this(new MyPoint(x1,y1), new MyPoint(x2,y2), new MyPoint(x3,y3));
    }
    public MyTriangle(MyPoint v1, MyPoint v2, MyPoint v3){
        this.v1=v1; this.v2=v2; this.v3=v3;
    }
    public double getPerimeter(){
        return v1.distance(v2) + v2.distance(v3) + v3.distance(v1);
    }
    public String printType(){
        double a = v1.distance(v2), b = v2.distance(v3), c = v3.distance(v1);
        final double EPS = 1e-6;
        boolean ab = Math.abs(a-b) < EPS, bc = Math.abs(b-c) < EPS, ca = Math.abs(c-a) < EPS;
        if (ab && bc) return "equilateral";
        if (ab || bc || ca) return "isosceles";
        return "scalene";
    }
    @Override public String toString(){
        return "MyTriangle[v1=" + v1 + ",v2=" + v2 + ",v3=" + v3 + "]";
    }
}
