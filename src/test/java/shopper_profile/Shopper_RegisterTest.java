package shopper_profile;

import  org.testng.annotations.Test;

import com.ruralMart.api.pojoutility.RegistrationPojo;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Shopper_RegisterTest {

	@Test
	public void shopperRegisterTest() {
		RegistrationPojo pojo = new RegistrationPojo(
			    "Bangalore",
			    "India",
			    "nareshtest123@gmail.com",
			    "Naresh",
			    "MALE",
			    "Kumar",
			    "Test@12345",
			    9883742507L,
			    "Karnataka",
			    "ALPHA"
			);
		given()
		    .relaxedHTTPSValidation()
		    .contentType(ContentType.JSON)
		   // .baseUri("https://www.shoppersstack.com/shopping")
		    .body(pojo)
		.when()
		     .post("https://www.shoppersstack.com/shopping/shoppers")
		.then()
		   .statusCode(201)
		   .log().all();
		   
	}
}
