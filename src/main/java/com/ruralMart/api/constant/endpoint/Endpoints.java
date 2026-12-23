package com.ruralMart.api.constant.endpoint;

public interface Endpoints {

	//endpoints for Shopper Profile
	public String Register_Shoppers ="/shoppers";
	
	public String get_Shopper_By_ShopperId ="/shoppers/{shopperId}";
	
	public String update_Shopper ="/shoppers/{shopperId}";
	
	public String shopper_Login ="/users/login";
	
	public String default_products ="/products/alpha";
	
	public String shopper_cart ="/shoppers/{shopperId}/carts";
	
	public String get_Shopper_Cart ="/shoppers/{shopperId}/carts";
	
	public String update_cart ="/shoppers/{shopperId}/carts/{itemId}";
	
	public String delete_cart ="/shoppers/{shopperId}/carts/{productId}";
}
