package entity;

import enums.UserRole;
import enums.UserStatus;

public class User {
    private int id;
    private String name;
    private String password;
    private UserRole role;
    private UserStatus status;

    public User(int id, String name, String password, UserRole role, UserStatus status) {
        this.id = id;
        setName(name);
        setPassword(password);
        this.role = role;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
       if (name !=null && name.length() > 1)this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
       if (password !=null && password.length() > 0)this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
