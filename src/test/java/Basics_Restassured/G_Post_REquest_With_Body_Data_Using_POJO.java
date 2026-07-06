package Basics_Restassured;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class G_Post_REquest_With_Body_Data_Using_POJO 
{
	public static void main(String[] args) 
	{
	G_Simple_Json_POJO_Class simple=new G_Simple_Json_POJO_Class();
	simple.setFiratName("Prashant");
	simple.setLastName("Singh");
	simple.setId("prashanttt");
	simple.setDesigation("TL");
	simple.setCompanyName("ABC");
	
	Response res=
			given()
			.contentType(ContentType.JSON)
			.body(simple)
			.when()
			.post("http://localhost:3000/EmployessInformations");

			System.out.println("Status code is ");
			System.out.println(res.statusCode());

			System.out.println("response body data is");
			System.out.println(res.asString());

	
	
}
}