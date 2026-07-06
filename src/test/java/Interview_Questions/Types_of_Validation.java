package Interview_Questions;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.Assert;

public class Types_of_Validation
{
	 public static void main(String[] args)
	 {
		 
		 // 1. Status Code Validation
		 Response res1=
				 given()
				 .contentType(ContentType.JSON)
				 .when()
				 .get("http://localhost:3000/APIStudents");
		 
	        res1.then()
	           .statusCode(200);
		 System.out.println("Validated 1");
				
	     //  2. Response Body Validation
		 Response res2=
				 given()
				 .contentType(ContentType.JSON)
				 .when()
				 .get("http://localhost:3000/APIStudents");

	        res2.then()
	                .body("[0].firstname", equalTo("Sanjeev"))
	                .body("[0].lastname", equalTo("Thakur"));
	        System.out.println("Validated 2");
	        
	        // 3. Header Validation
	        Response res3=
					 given()
					 .contentType(ContentType.JSON)
					 .when()
					 .get("http://localhost:3000/APIStudents");


	        res3.then()
	                .header("Content-Type", containsString("application/json"));
	        System.out.println("Validated 3");

	       // Why containsString() instead of "application/json"?
	        //Because your server may return:
	        //application/json; charset=utf-8
	        //Using containsString("application/json") works in both cases.

	       // 4. Response Time Validation
	        Response res4=
					 given()
					 .contentType(ContentType.JSON)
					 .when()
					 .get("http://localhost:3000/APIStudents");

	        res4.then()
	                .time(lessThan(3000L));
	                 System.out.println("Validated 4");
	        
	        // 5. Cookie Validation
	           /*Response res5=
	    		        given()
	    				.contentType(ContentType.JSON)
	    				.when()
	    				.get("http://localhost:3000/APIStudents");

	        res5.then()
	                .cookie("cookieName");
	                 System.out.println("Validated 5");*/

	        //This code works only if your API returns a cookie.
	        //If your localhost API does not return cookies, then this validation will fail.

	        // 6. JSON Path Validation
	          Response res6=
	    				given()
	    				.contentType(ContentType.JSON)
	    				.when()
	    				.get("http://localhost:3000/APIStudents");

	String firstName =res6.jsonPath().getString("[0].firstname");
	System.out.println(firstName);
	Assert.assertEquals(firstName, "Sanjeev");
	 System.out.println("Validated 6");
	        
	        // 7. Multiple Validations
	        Response res7=
				     given()
				     .contentType(ContentType.JSON)
				     .when()
				     .get("http://localhost:3000/APIStudents");

	        res7.then()
	                .statusCode(200)
	                .header("Content-Type", containsString("application/json"))
	                .body("[0].id", equalTo("abcd"))
	                .body("[0].firstname", equalTo("Sanjeev"))
	                .body("[0].lastname", equalTo("Thakur"));
	        System.out.println("Validated 7");
	 }
}
