package static_package;

public class Counter {

    public static int count= 0;

    //creating a contructor
    public Counter(){
        count++;
        System.out.println("Counter object is created");
    }

    public static void showCount(){
        System.out.println("Total object created = "+count);
    }
}
