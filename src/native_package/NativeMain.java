package native_package;

public class NativeMain {

    public static void main(String[] args) {

        NativeExample ne = new NativeExample();

        // Call the native method
        // This will throw UnsatisfiedLinkError if library not actually loaded
        try {
            ne.showMessage();
        } catch (UnsatisfiedLinkError e) {
            System.out.println("Native method not implemented in Java. Error: " + e);
        }
    }
}
