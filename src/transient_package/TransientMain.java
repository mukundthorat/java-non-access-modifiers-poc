package transient_package;

import java.io.*;
public class TransientMain {
    public static void main(String[] args) {
        User user = new User("admin", "secret123");
        // Serialization
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("user.ser"))) {

            oos.writeObject(user);
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Deserialization
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("user.ser"))) {

            User savedUser = (User) ois.readObject();

            System.out.println("Username : " + savedUser.username);
            System.out.println("Password : " + savedUser.password);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
