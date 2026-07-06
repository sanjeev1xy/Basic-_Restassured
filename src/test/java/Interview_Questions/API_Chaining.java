package Interview_Questions;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class API_Chaining 
{
    public static void main(String[] args) 
    {
    	//O/P:-Extracted Value: Sanjeev
        
        Response res = 
        		given()
                .contentType(ContentType.JSON)               // request type
                .when()
                .get("http://localhost:3000/APIStudents");   // FIRST API

 
        String response = res.asString();                     // Convert response to String
        JsonPath jp = new JsonPath(response);                 // Parse JSON response
        String firstName = jp.getString("[0].firstname");     // APIStudents data

        System.out.println("Extracted Value: " + firstName);

        // SECOND API CALL (API CHAINING STARTS HERE)
        given()
        .contentType(ContentType.JSON)                          // request type
         .body("{\"firstname\":\"" + firstName + "\"}")         // using value from first API
         .when()
         .post("http://localhost:3000/EmployessInformations")   // SECOND API
         .then()
         .statusCode(201);
    }
}