package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

import java.math.BigDecimal;


/**
 * @author: Tirabassi, Luca (tirabluc)
 * AddressModel representing the Adress.
 */
public class AddressModel {

    private final SimpleObjectProperty<BigDecimal> addressId;
    private final StringProperty street;
    private final StringProperty houseNo;
    private final StringProperty zipCode;
    private final StringProperty cityName;
    private final StringProperty country;

    public AddressModel(SimpleObjectProperty<BigDecimal> addressId, StringProperty street, StringProperty houseNo, StringProperty zipCode, StringProperty cityName, StringProperty country) {
        this.addressId = addressId;
        this.street = street;
        this.houseNo = houseNo;
        this.zipCode = zipCode;
        this.cityName = cityName;
        this.country = country;
    }

    /*
    * The getter methods.
    * */
    public String getStreet() {
        return street.get();
    }

    public BigDecimal getAddressId() {
        return addressId.get();
    }

    public String getHouseNo() {
        return houseNo.get();
    }

    public String getZipCode() {
        return zipCode.get();
    }

    public String getCityName() {
        return cityName.get();
    }

    public String getCountry() {
        return country.get();
    }

    /*
    * The setter methods.
    * */
    public void setHouseNo(String houseNo) {
        this.houseNo.set(houseNo);
    }

    public void setStreet(String street) {
        this.street.set(street);
    }

    public void setZipCode(String zipCode) {
        this.zipCode.set(zipCode);
    }

    public void setCityName(String cityName) {
        this.cityName.set(cityName);
    }

    public void setCountry(String country) {
        this.country.set(country);
    }

    /*
    * The properties.
    * */
    public StringProperty streetProperty() {
        return street;
    }

    public StringProperty houseNoProperty() {
        return houseNo;
    }

    public StringProperty zipCodeProperty() {
        return zipCode;
    }

    public StringProperty cityNameProperty() {
        return cityName;
    }

    public StringProperty countryProperty() {
        return country;
    }

    public SimpleObjectProperty<BigDecimal> addressIdProperty() {
        return addressId;
    }
}
