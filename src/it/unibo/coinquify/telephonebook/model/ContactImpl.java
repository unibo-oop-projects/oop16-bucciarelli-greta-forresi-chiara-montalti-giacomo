package it.unibo.coinquify.telephonebook.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Optional;

import it.unibo.coinquify.utils.Constants;
import it.unibo.coinquify.utils.PhoneNumberPresentException;

public class ContactImpl implements Contact, Serializable {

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

    public ContactImpl(String name, String surname, String fiscalCode, String phoneNumber, Optional<Date> birthday,
            String address, String email, String homeNumber, String workNumber)
            throws IllegalArgumentException, PhoneNumberPresentException {
        if (name == null || surname == null || fiscalCode == null || phoneNumber == null || birthday == null
                || address == null || email == null || homeNumber == null || workNumber == null || name.isEmpty()
                || surname.isEmpty() || phoneNumber.isEmpty()
                || (phoneNumber.length() > Constants.PHONENUMBER_MAX_LENGTH)
                || (homeNumber.length() > Constants.PHONENUMBER_MAX_LENGTH)
                || (workNumber.length() > Constants.PHONENUMBER_MAX_LENGTH)
                || (fiscalCode.length() > 0 && fiscalCode.length() != Constants.FISCALCODE_LENGTH)) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.surname = surname;
        this.fiscalCode = fiscalCode;
        this.phoneNumber = phoneNumber;
        if (birthday.isPresent()) {
            this.birthday = birthday.get();
        } else {
            this.birthday = null;
        }
        this.address = address;
        this.email = email;
        this.homePhoneNumber = homeNumber;
        this.workPhoneNumber = workNumber;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getSurname() {
        return this.surname;
    }

    @Override
    public String getFiscalCode() {
        return this.fiscalCode;
    }

    @Override
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Override
    public Optional<Date> getBirthday() {
        if (this.birthday == null) {
            return Optional.empty();
        } else {
            return Optional.of(this.birthday);
        }
    }

    @Override
    public String getAddress() {
        return this.address;
    }

    @Override
    public String getEmail() {
        return this.email;
    }

    @Override
    public String getHomePhoneNumber() {
        return this.homePhoneNumber;
    }

    @Override
    public String getWorkPhoneNumber() {
        return this.workPhoneNumber;
    }

    @Override
    public String toString() {
        return this.name + this.surname + this.phoneNumber + this.fiscalCode + this.birthday + this.address + this.email + this.homePhoneNumber + this.workPhoneNumber;
    }

}
