public class Book2 {
    private String name;
    private Author[] authors;
    private double price;
    private int qty;

    public Book2(String name, Author[] authors, double price) { this(name, authors, price, 0); }
    public Book2(String name, Author[] authors, double price, int qty) {
        this.name=name; this.authors=authors; this.price=price; this.qty=qty;
    }
    public String getName(){ return name; }
    public Author[] getAuthors(){ return authors; }
    public double getPrice(){ return price; }
    public void setPrice(double price){ this.price = price; }
    public int getQty(){ return qty; }
    public void setQty(int qty){ this.qty = qty; }

    @Override public String toString(){
        StringBuilder sb = new StringBuilder("Book2[name=").append(name).append(",authors={");
        for (int i=0;i<authors.length;i++){
            sb.append(authors[i]);
            if (i<authors.length-1) sb.append(",");
        }
        sb.append("},price=").append(price).append(",qty=").append(qty).append("]");
        return sb.toString();
    }
}
