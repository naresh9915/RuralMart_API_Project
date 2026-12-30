package shopper_Address;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;
import com.ruralMart.api.pojoutility.AddressPojo;

import static io.restassured.RestAssured.*;

public class Shopper_AddressTest extends BaseApiClass  {

	@Test
	public void addNewAddressTest() {
		 AddressPojo address = new AddressPojo(
		            0,
		            "Building A",
		            "Bangalore",
		            "India",
		            "Near Metro Station",
		            "Naresh Kumar",
		            "9876543210",
		            "432101",
		            "Karnataka",
		            "BTM Layout",
		            "HOME"
		        );
		 given()
         .pathParam("shopperId", 549548)
         .spec(reqSpecObj)
         .body(address)

     .when()
         .post(Endpoints.add_new_Address)

     .then()
         .spec(respSpecObj)
         .statusCode(201)
         .log().all();
	}
	
}
