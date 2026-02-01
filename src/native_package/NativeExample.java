package native_package;

public class NativeExample {

    // native method declaration
    public native void showMessage();

    // Load native library (for real usage)
    static {
        System.loadLibrary("NativeLib"); // hypothetical, just for illustration
    }
}
