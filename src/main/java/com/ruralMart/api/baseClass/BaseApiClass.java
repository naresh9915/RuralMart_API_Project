package com.ruralMart.api.baseClass;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ruralMart.api.bearertokenutility.TokenUtility;
import com.ruralMart.api.genericutility.ExcelUtility;
import com.ruralMart.api.genericutility.FileUtility;
import com.ruralMart.api.genericutility.JavaUtility;
import com.ruralMart.api.pojoutility.RegistrationPojo;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiClass {

    public String projectName;
    public RegistrationPojo pojoObj;

    public static RequestSpecification reqSpecObj;
    public static ResponseSpecification respSpecObj;

    public static String token;

    public FileUtility fUtil = new FileUtility();
    public JavaUtility jutil= new JavaUtility();
    public ExcelUtility excelUtil= new ExcelUtility();
  

    @BeforeSuite
    public void configBS() throws IOException {

        System.out.println("Before Suite");

        // Generate Bearer Token
        String token = TokenUtility.getToken();

        // Request Specification
        RequestSpecBuilder builder = new RequestSpecBuilder();
        
        //to provide contennt type
        builder.setContentType(ContentType.JSON);
        
        //to provide Base uri
        builder.setBaseUri(fUtil.getDataFromPropertiesFile("BASEUri"));
            
        // Add Bearer Token
        builder.addHeader("Authorization", "Bearer " + token);
        
        //to handle SSLHandshakeException
        builder.setRelaxedHTTPSValidation();
        
        //Shhoper id for the user
      //  builder.addPathParam("shopperId", 549548);
        
        //to build all the preconditions
        reqSpecObj = builder.build();

        // Response Specification
        ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
        
        //expected response in content type
        resBuilder.expectContentType(ContentType.JSON);
        
        
        
        //to build all the expected response
        respSpecObj = resBuilder.build();
    }

    @AfterSuite
    public void configAS() {

        System.out.println("After Suite");
    }
}

