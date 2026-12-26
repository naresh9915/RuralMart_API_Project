package shopper_Order;


import org.json.JSONObject;
import org.testng.annotations.Test;

import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;
import com.ruralMart.api.pojoutility.AddressPojo;
import com.ruralMart.api.pojoutility.OrderPojo;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class Shopper_OrderTest extends BaseApiClass {

    int shopperId = 549548;

    // Step 1: Add product to cart
    @Test(priority = 1)
    public void addToCartTest() {

        JSONObject obj = new JSONObject();

        obj.put("productId", 26227);
        obj.put("quantity", 1);

        given()
            .pathParam("shopperId", shopperId)
            .spec(reqSpecObj)
            .body(obj.toString())

        .when()
            .post(Endpoints.shopper_cart)

        .then()
            .spec(respSpecObj)
            .statusCode(201)
            .log().all();
            
    }

    // Step 2: Place order from cart
    @Test(priority = 2)
    public void place_order_from_cart() {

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

        OrderPojo order = new OrderPojo(address, "COD");

        given()
            .pathParam("shopperId", shopperId)
            .spec(reqSpecObj)
            .body(order)

        .when()
            .post(Endpoints.create_Order)

        .then()
            .spec(respSpecObj)
            .statusCode(201)
            .log().all();
    }
}
