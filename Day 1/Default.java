class Main{
    int a;
    byte b;
    short s;
    long l;
    double d;
    float f;
    char c;
    boolean bool;
    String str;
    public void print()
    {
        System.out.println(a);
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(d);
        System.out.println(f);
        System.out.println(c);
        System.out.println(bool);
        System.out.println(str);
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        obj.print();
    }
}
