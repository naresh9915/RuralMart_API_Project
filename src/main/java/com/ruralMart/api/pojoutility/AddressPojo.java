package com.ruralMart.api.pojoutility;

public class AddressPojo {

    private int addressId;
    private String buildingInfo;
    private String city;
    private String country;
    private String landmark;
    private String name;
    private String phone;
    private String pincode;
    private String state;
    private String streetInfo;
    private String type;
    
    public AddressPojo() {}

    public AddressPojo(int addressId, String buildingInfo, String city,
            String country, String landmark, String name, String phone,
            String pincode, String state, String streetInfo, String type) {

        this.addressId = addressId;
        this.buildingInfo = buildingInfo;
        this.city = city;
        this.country = country;
        this.landmark = landmark;
        this.name = name;
        this.phone = phone;
        this.pincode = pincode;
        this.state = state;
        this.streetInfo = streetInfo;
        this.type = type;
    }

    public int getAddressId() {
        return addressId;
    }

    public String getBuildingInfo() {
        return buildingInfo;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getLandmark() {
        return landmark;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getPincode() {
        return pincode;
    }

    public String getState() {
        return state;
    }

    public String getStreetInfo() {
        return streetInfo;
    }

    public String getType() {
        return type;
    }
}

