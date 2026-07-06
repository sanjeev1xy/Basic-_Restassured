package Basics_Restassured;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class A1_Get_API_Validation 
{
    public static void main(String[] args) 
    {
        Response res =
        given()
        .contentType(ContentType.JSON)
        .when()
        .get("http://localhost:3000/APIStudents");
        
        System.out.println("Status Code : " + res.statusCode());
        System.out.println("Response Body : ");
        System.out.println(res.asString());
         
        //1. Status Code Validation
        if(res.statusCode() == 200)
        {
            System.out.println("Status Code Validation Passed");
        }
        else
        {
            System.out.println("Status Code Validation Failed");
        }
        
        //2. Response Body Not Empty Validation
        if(!res.asString().isEmpty())
        {
            System.out.println("Response Body Validation Passed");
        }
        else
        {
            System.out.println("Response Body Validation Failed");
        }
        
        //3. Specific Field Value Validation
        //Example: Validate the first employee's first name.

        String fname = res.jsonPath().getString("[0].firstname");

        if(fname.equals("Sanjeev"))
        {
            System.out.println("Firstname Validation Passed");
        }
        else
        {
            System.out.println("Firstname Validation Failed");
        }
    }

}