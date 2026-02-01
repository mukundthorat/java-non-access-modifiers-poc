package static_package;

public class StaticMain {
    public static void main(String[] args) {
        Counter c1=new Counter();
        Counter c2=new Counter();
        Counter c3=new Counter();

        Counter.showCount();
    }
}
