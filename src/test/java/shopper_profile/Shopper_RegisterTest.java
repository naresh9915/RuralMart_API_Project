package shopper_profile;

import org.json.JSONObject;
import org.testng.annotations.Listeners;
import  org.testng.annotations.Test;
import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;
import com.ruralMart.api.pojoutility.RegistrationPojo;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

@Listeners(com.ruralMart.api.listnerutility.ListnerUtility.class)
public class Shopper_RegisterTest extends BaseApiClass {

	int shopperId;
	String emailId;
	String password;
	
	//Register as a shopper
	@Test(priority = 1)
	public void shopperRegisterTest() {
		 emailId = "naresh"+jutil.getRandomNumber()+"@gmail.com";
		 password = "Test@"+jutil.getRandomNumber();
		
		RegistrationPojo pojoObj = new RegistrationPojo(
			    "Bangalore",
			    "India",
			    emailId,
			    "Naresh",
			    "MALE",
			    "Kumar",
			    password,
			    9888634622L,
			    "Karnataka",
			    "ALPHA");
			
		Response res = given()
		    .spec(reqSpecObj)
		    .body(pojoObj)
		.when()
		     .post(Endpoints.Register_Shoppers)
		.then()
		   .spec(respSpecObj)
		   .statusCode(201)
		   .log().body()
		   .extract().response();
		   shopperId = res.jsonPath().getInt("data.userId");
		   
	}
	
	//Find Shopper data by shopperId
	
	@Test(priority = 2)
	public void getUserByShopperId() {
		given()
	    .spec(reqSpecObj)
	    .pathParam("shopperId", shopperId)
	.when()
	     .get(Endpoints.get_Shopper_By_ShopperId)
	.then()
	   .spec(respSpecObj)
	   .statusCode(200)
	   .log().body();
	}
	
	//Update the shopper Details
	
	@Test(priority = 3)
	public void updateShopperTest() {
		RegistrationPojo pojoObj = new RegistrationPojo(
			    "Bangalore",
			    "India",
			    emailId,
			    "Rahul",
			    "MALE",
			    "Kumar",
			    password,
			    9888634622L,
			    "Karnataka",
			    "ALPHA");
		given()
		.spec(reqSpecObj)
		.body(pojoObj)
		.pathParam("shopperId",shopperId )
		.when()
		.patch(Endpoints.update_Shopper)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
	}
	
	//Shopper Login
	@Test(priority = 4)
	public void shopperLoginTest() {
		JSONObject obj = new JSONObject();

		obj.put("email",emailId );
		obj.put("password",password );
		obj.put("role", "SHOPPER");
		
		given()
		.spec(reqSpecObj)
		.body(obj.toString())
		.when()
		.post(Endpoints.shopper_Login)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
	}
	
}
