package scaler.Users;

import lombok.Getter;

@Getter
public class User {
    private String name ;
    private String email ;
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public void changeEmail(String email){
        this.email = email;
    }
}
