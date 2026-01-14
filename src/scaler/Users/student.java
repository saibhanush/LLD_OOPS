package scaler.Users;

import lombok.Getter;

@Getter

public class student extends User {
    private long id;
    private String batchName;
    private double psp;
    private studentstatus status = studentstatus.ACTIVE;
    //parameterised ctor
    public student(String name, String email, String batchName, double psp) {
        super(name, email);
        if(psp<0||psp>100){
            throw new IllegalArgumentException("psp must be between 0 and 100");
        }
        this.batchName = batchName;
        this.psp = psp;
    }

    public void changeStatus(studentstatus status){
        this.status = status;
    }




}
