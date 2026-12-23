package product;

import java.io.IOException;
import org.testng.annotations.Test;
import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;
import static io.restassured.RestAssured.*;

public class ShopperGetProductTest extends BaseApiClass {
	
	@Test
	public void getProductTest() throws IOException {
		
		given()
		.spec(reqSpecObj)
		.when()
		.get(Endpoints.default_products)
		.then()
		.spec(respSpecObj)
		.statusCode(200)
		.log().body();
	}
}
