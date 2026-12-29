package com.ruralMart.api.constant.endpoint;

public interface Endpoints {

	//endpoints for Shopper Profile Module
	public String Register_Shoppers ="/shoppers";
	
	public String get_Shopper_By_ShopperId ="/shoppers/{shopperId}";
	
	public String update_Shopper ="/shoppers/{shopperId}";
	
	public String shopper_Login ="/users/login";
	
	//endpoints for Product View Action Module
	public String default_products ="/products/alpha";

    public String all_products ="/products";
    
    //endpoints for Shopper Cart Module
	public String shopper_cart ="/shoppers/{shopperId}/carts";
	
	public String get_Shopper_Cart ="/shoppers/{shopperId}/carts";
	
	public String update_cart ="/shoppers/{shopperId}/carts/{itemId}";
	
	public String delete_cart ="/shoppers/{shopperId}/carts/{productId}";
	
	//endpoints for Shopper Order Module
	public String create_Order  = "/shoppers/{shopperId}/orders";
	
	public String get_Order_History ="/shoppers/{shopperId}/orders";
	
	public String update_Order ="/shoppers/{shopperId}/orders/{orderId}";
	
	public String generate_Invoice ="/shoppers/{shopperId}/orders/{orderId}/invoice";
	
	//endpoints for Shopper Address
	public String add_new_Address ="/shoppers/{shopperId}/address";

}
