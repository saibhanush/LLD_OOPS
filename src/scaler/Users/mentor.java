package scaler.Users;

import lombok.Getter;

@Getter
public class mentor extends User {
    private String experience;
    public mentor(String name, String email, String experience) {
        super(name, email);
        this.experience = experience;
    }

}
