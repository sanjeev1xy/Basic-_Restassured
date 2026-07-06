package Basics_Restassured;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class C_Post_Request_With_Complex_Json_Using_OrgJson 
{
public static void main(String[] args) 
{
JSONObject innerObject=new JSONObject();
innerObject.put("houseNo", "2918");
innerObject.put("Sector", "23");
innerObject.put("Landmark", "Near sector 23");

JSONObject outerObject=new JSONObject();
outerObject.put("firstname", "DC");
outerObject.put("lastname", "Channa");
outerObject.put("id", "dcdcdc");
outerObject.put("desigation", "STL");
outerObject.put("Address", innerObject);

Response res=
given()
.contentType(ContentType.JSON)
.body(outerObject.toString())
.when()
.post("http://localhost:3000/DevopsStudents");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());

}
}
