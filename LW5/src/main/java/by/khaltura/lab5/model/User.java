package by.khaltura.lab5.model;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String login;
    private byte[] password;
    private String fullName;
    private String phone;
    private Role role;

    public User() {
    }

    public User(String login, byte[] password, String fullName, String phone, Role role) {
        this.login = login;
        this.password = password;
        this.fullName = fullName;
        this.phone = phone;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public byte[] getPassword() { return password; }
    public void setPassword(byte[] password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public boolean isCustomer() { return role != null && role.isCustomer(); }
    public boolean isExecutor() { return role != null && role.isExecutor(); }
    public boolean isAdmin() { return role == Role.ADMIN; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return id == other.id && Objects.equals(login, other.login) && Arrays.equals(password, other.password)
                && Objects.equals(fullName, other.fullName) && Objects.equals(phone, other.phone) && role == other.role;
    }

    @Override
    public int hashCode() {
        return 31 * Objects.hash(id, login, fullName, phone, role) + Arrays.hashCode(password);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", login='" + login + "', fullName='" + fullName + "', role=" + role + "}";
    }
}
