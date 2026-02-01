package transient_package;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID=1L;

    public String username;

    //transient field
    public transient String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
