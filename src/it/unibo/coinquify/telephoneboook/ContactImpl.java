package it.unibo.coinquify.telephoneboook;

import java.util.Date;

public class ContactImpl implements Contact{
    //
    private String name;
    private String surname;
    private String fiscalCode;
    private String phoneNumber;
    private Date birthday;
    private String address;
    private String email;
    private String homePhoneNumber;
    private String workPhoneNumber;

    @Override
    public String getName() {
        // TODO Auto-generated method stub
        return this.name;
    }

    @Override
    public String getSurname() {
        // TODO Auto-generated method stub
        return this.surname;
    }

    @Override
    public String getFiscalCode() {
        // TODO Auto-generated method stub
        return this.fiscalCode;
    }

    @Override
    public String getPhoneNumber() {
        // TODO Auto-generated method stub
        return this.phoneNumber;
    }

    @Override
    public Date getBirthDay() {
        // TODO Auto-generated method stub
        return this.birthday;
    }

    @Override
    public String getAddress() {
        // TODO Auto-generated method stub
        return this.address;
    }

    @Override
    public String getEmail() {
        // TODO Auto-generated method stub
        return this.email;
    }

    @Override
    public String getHomePhoneNumber() {
        // TODO Auto-generated method stub
        return this.homePhoneNumber;
    }

    @Override
    public String getWorkPhoneNumber() {
        // TODO Auto-generated method stub
        return this.workPhoneNumber;
    }

}
