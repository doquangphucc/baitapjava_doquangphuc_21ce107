public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1.1 Circle ===");
        Circle c1 = new Circle();
        Circle c2 = new Circle(2.5, "green");
        System.out.println(c1 + " area=" + c1.getArea());
        System.out.println(c2 + " area=" + c2.getArea());

        System.out.println("\n=== 1.2 Circle2 ===");
        Circle2 c21 = new Circle2();
        Circle2 c22 = new Circle2(3.0);
        System.out.println(c21 + " A=" + c21.getArea() + " C=" + c21.getCircumference());
        System.out.println(c22 + " A=" + c22.getArea() + " C=" + c22.getCircumference());

        System.out.println("\n=== 1.3 Rectangle ===");
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(2.0f, 4.0f);
        System.out.println(r1 + " A=" + r1.getArea() + " P=" + r1.getPerimeter());
        System.out.println(r2 + " A=" + r2.getArea() + " P=" + r2.getPerimeter());

        System.out.println("\n=== 1.4 Employee ===");
        Employee e1 = new Employee(1, "Quang", "Phuc", 10_000_000);
        System.out.println(e1 + " annual=" + e1.getAnnualSalary());
        e1.raiseSalary(10);
        System.out.println("After raise: " + e1 + " annual=" + e1.getAnnualSalary());

        System.out.println("\n=== 1.5 InvoiceItem ===");
        InvoiceItem iv1 = new InvoiceItem("A1", "Java Book", 3, 125.5);
        System.out.println(iv1 + " total=" + iv1.getTotal());

        System.out.println("\n=== 1.6 Account ===");
        Account acc1 = new Account("001", "Alice", 1000);
        Account acc2 = new Account("002", "Bob", 300);
        acc1.credit(200);
        acc1.debit(150);
        acc1.transferTo(acc2, 400);
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\n=== 1.7 Date ===");
        Date d1 = new Date(29, 2, 2024); // năm nhuận
        System.out.println("Date d1 = " + d1);
        d1.setDate(31, 12, 2025);
        System.out.println("Updated d1 = " + d1);

        System.out.println("\n=== 1.8 Time ===");
        Time t1 = new Time(23, 59, 58);
        System.out.println("t1 = " + t1);
        t1.nextSecond().nextSecond();
        System.out.println("t1 after +2s = " + t1);
        t1.previousSecond();
        System.out.println("t1 after -1s = " + t1);

        System.out.println("\n=== 2.1 Author & Book ===");
        Author au1 = new Author("EH Chua", "ehchua@ntu.edu.sg", 'm');
        Book b1 = new Book("OOP Basics", au1, 19.9, 10);
        System.out.println(b1);
        System.out.println("Author name via book = " + b1.getAuthorName());

        System.out.println("\n=== 2.2 Book2 (multiple Authors) ===");
        Author[] aus = {
                new Author("Alice", "a@example.com", 'f'),
                new Author("Bob", "b@example.com", 'm')
        };
        Book2 b2 = new Book2("Team Writing", aus, 29.9, 5);
        System.out.println(b2);

        System.out.println("\n=== 2.3 MyPoint ===");
        MyPoint p0 = new MyPoint();
        MyPoint p1 = new MyPoint(3, 4);
        System.out.println("p0=" + p0 + ", p1=" + p1 + ", dist=" + p0.distance(p1));

        System.out.println("\n=== 2.4 MyLine ===");
        MyLine l1 = new MyLine(new MyPoint(0, 0), new MyPoint(6, 8));
        System.out.println(l1 + " length=" + l1.getLength() + " gradient=" + l1.getGradient());

        System.out.println("\n=== 2.5 MyTriangle ===");
        MyTriangle tri1 = new MyTriangle(new MyPoint(0,0), new MyPoint(2,0), new MyPoint(1,(int)Math.round(Math.sqrt(3))));
        MyTriangle tri2 = new MyTriangle(0,0, 3,0, 2,2);
        System.out.println(tri1 + " perimeter=" + tri1.getPerimeter() + " type=" + tri1.printType());
        System.out.println(tri2 + " perimeter=" + tri2.getPerimeter() + " type=" + tri2.printType());

        System.out.println("\nOK!");
    }
}
