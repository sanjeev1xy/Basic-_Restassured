package Interview_Questions;
/*
 Actual Code is : Assert.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur");
 Wrong code change it just only for Hard_assertion lastname=Thakur1 i.e
 Assert.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur1");
 */

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;

import static io.restassured.RestAssured.*;

public class Hard_Assertion 
{
    public static void main(String[] args) 
    {
        Response response =
                given()
                     .contentType(ContentType.JSON)
                .when()
                    .get("http://localhost:3000/APIStudents");

        // ✅ Status Code validation
        Assert.assertEquals(response.getStatusCode(), 200);

        // ✅ Validate first object (index 0)
        Assert.assertEquals(response.jsonPath().getString("[0].firstname"), "Sanjeev");
        Assert.assertEquals(response.jsonPath().getString("[0].lastname"), "Thakur1");

        // ✅ Validate second object (index 1)
        Assert.assertEquals(response.jsonPath().getString("[1].firatName"), "DC");
        Assert.assertEquals(response.jsonPath().getString("[1].lastName"), "Channa");

        System.out.println("All validations passed");
    }
}