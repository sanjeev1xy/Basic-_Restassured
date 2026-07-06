package Basics_Restassured;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class A_Get_Request 
{
public static void main(String[] args) 
{
	Response res=
given()
.contentType(ContentType.JSON)
.when()
.get("http://localhost:3000/APIStudents");
System.out.println("status code is "+res.statusCode());
System.out.println("Response data is ");
System.out.println(res.asString()); // we are converting into string format 
}
}



