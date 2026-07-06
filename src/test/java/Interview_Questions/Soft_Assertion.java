package Interview_Questions;
/*
Actual Code is : Assert.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur");
Wrong code change it just only for Soft_assertion lastname=Thakur1 i.e
Assert.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur1");
*/

import static io.restassured.RestAssured.given;

import org.testng.asserts.SoftAssert;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Soft_Assertion 
{
    public static void main(String[] args) 
    {
        Response response =
                given()
                    .contentType(ContentType.JSON)
                .when()
                    .get("http://localhost:3000/APIStudents");

        SoftAssert soft = new SoftAssert();
        
        // Status Code Validation
        soft.assertEquals(response.getStatusCode(), 200);

        // First Object Validation
        soft.assertEquals(response.jsonPath().getString("[0].firstname"), "Sanjeev");
        soft.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur1");

        // Second Object Validation
        soft.assertEquals(response.jsonPath().getString("[1].firatName"), "DC");
        soft.assertEquals(response.jsonPath().getString("[1].lastName"), "Channa");

        System.out.println("Execution continues...");

        soft.assertAll();
    }
}