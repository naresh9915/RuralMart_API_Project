package shopper_Cart;

import org.json.JSONObject;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

@Listeners(com.ruralMart.api.listnerutility.ListnerUtility.class)
public class CartTest extends BaseApiClass {
	
	int itemId;
	int productId;

	@Test(priority = 1)
	public void addToCartTest() {
		
		JSONObject obj = new JSONObject();
         
		obj.put("productId", 26242);
		obj.put("quantity", 10);
		
		Response res = given()
		.pathParam("shopperId", 549548)
		.spec(reqSpecObj)
		.body(obj.toString())
		.when()
		.post(Endpoints.shopper_cart)
		.then()
		.spec(respSpecObj)
		.statusCode(201)
		.log().body()
		.extract().response();
		 itemId = res.jsonPath().getInt("data.itemId");
		 productId = res.jsonPath().getInt("data.productId");
		
	}
	
	@Test(priority = 2)
	public void getCartTest() {
		given()
		.pathParam("shopperId", 549548)
		
		.spec(reqSpecObj)
		.when()
		.get(Endpoints.get_Shopper_Cart)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
		
	}
	
	@Test(priority = 3)
	public void updateCartTest() {
		
		JSONObject obj = new JSONObject();

		obj.put("productId", 26242);
		obj.put("quantity", 5);
		
		given()
		.pathParam("shopperId", 549548)
		.pathParam("itemId", itemId)
		.spec(reqSpecObj)
		.body(obj.toString())
		.when()
		.put(Endpoints.update_cart)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
	}
	
	@Test(priority = 4)
	public void deleteCartTest() {
		given()
		.pathParam("shopperId", 549548)
		.pathParam("productId", 26242)
		.spec(reqSpecObj)
		.when()
		.delete(Endpoints.delete_cart)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
		
	}
	
}
