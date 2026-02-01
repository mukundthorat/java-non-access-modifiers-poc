package final_package;

//final class - cannot be extended
public final class Parent {

    //final method cannot be overridden
    public final void showMessage(){
        System.out.println("This is a final method inside a final class");
    }
}
