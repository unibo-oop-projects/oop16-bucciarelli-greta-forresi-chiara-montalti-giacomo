package it.unibo.coinquify.telephoneboook;

import java.io.Serializable;
import java.util.Date;

public class ContactImpl implements Contact, Serializable{
    
    private static final long serialVersionUID = -6922110221313970443L;
    private String name;
    private String surname;
    private String fiscalCode;
    private String phoneNumber;
    private Date birthday;
    private String address;
    private String email;
    private String homePhoneNumber;
    private String workPhoneNumber;

    public ContactImpl(String name, String surname, String fiscalCode, String phoneNumber, Date birthday,
            String address, String email, String homePhoneNumber, String workPhoneNumber) {
        this.name = name;
        this.surname = surname;
        this.fiscalCode = fiscalCode;           //TODO Controllare le cifre
        this.phoneNumber = phoneNumber;         //TODO Controllare non ci siano lettere
        this.birthday = birthday;
        this.address = address;
        this.email = email;
        this.homePhoneNumber = homePhoneNumber;
        this.workPhoneNumber = workPhoneNumber;
    }
    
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
