package shopper_Order;

import org.testng.annotations.Test;
import com.ruralMart.api.baseClass.BaseApiClass;
import com.ruralMart.api.constant.endpoint.Endpoints;
import com.ruralMart.api.pojoutility.AddressPojo;
import com.ruralMart.api.pojoutility.OrderPojo;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class Shopper_OrderTest extends BaseApiClass {

    int shopperId = 549548;
    String orderId;

//    @Test(priority = 1)
//    public void place_order_from_cart() {
//
//        AddressPojo address = new AddressPojo(
//        		198594,
//            "Building A",
//            "Bangalore",
//            "India",
//            "Near Metro Station",
//            "Naresh Kumar",
//            "9876543210",
//            "432101",
//            "Karnataka",
//            "BTM Layout",
//            "HOME"
//        );
//
//        OrderPojo order = new OrderPojo(address, "COD");
//
//        given()
//            .pathParam("shopperId", shopperId)
//            .spec(reqSpecObj)
//            .body(order)
//
//        .when()
//            .post(Endpoints.create_Order)
//
//        .then()
//            .spec(respSpecObj)
//            .statusCode(201)
//            .log().all();
//    }
   
    @Test(priority = 2)
    public void getAllTheOrders() {
    	Response res = given()
        .pathParam("shopperId", shopperId)
        .spec(reqSpecObj)
       

    .when()
        .get(Endpoints.get_Order_History)

    .then()
        .spec(respSpecObj)
        .statusCode(200)
        .log().all()
        .extract().response();
    	
    	orderId = res.jsonPath().getString("data[0].orderId");
    }
    
    @Test(priority = 3)
    public void getInvoiceTest() {
    	
    	given()
        .pathParam("shopperId", shopperId)
        .pathParam("orderId", orderId)
        .spec(reqSpecObj)
      
    .when()
        .get(Endpoints.generate_Invoice)

    .then()
       // .spec(respSpecObj)
        .statusCode(200)
        .log().all();
    }
}
