package com.ruralMart.api.pojoutility;


public class OrderPojo {

    private AddressPojo address;
    private String paymentMode;
    
    public OrderPojo() {}

    public OrderPojo(AddressPojo address, String paymentMode) {
        this.address = address;
        this.paymentMode = paymentMode;
    }

    public AddressPojo getAddress() {
        return address;
    }

    public String getPaymentMode() {
        return paymentMode;
    }
}
