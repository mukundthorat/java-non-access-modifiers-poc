package synchronized_package;

public class SynchronizedMain {
    public static void main(String[] args) {
        Table table=new Table();

        Thread t1=new Thread(()-> table.printTable(2),"Thread-1");
        Thread t2=new Thread(() -> table.printTable(5),"Thread-2");

        t1.start();
        t2.start();
    }
}
