package Basics_Restassured;

import org.json.JSONObject;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class B_Post_Request_With_Simple_Json_Using_orgJson 
{
public static void main(String[] args) 
{
JSONObject requestBodyData=new JSONObject();
requestBodyData.put("firstname", "Sanjeev");
requestBodyData.put("lastname", "Thakur");
requestBodyData.put("desigation", "TL");
requestBodyData.put("id", "kumar");
System.out.println(requestBodyData);

Response res=
given()
.contentType(ContentType.JSON)
.body(requestBodyData.toString())
.when()
.post("http://localhost:3000/DevopsStudents");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());

}
}
