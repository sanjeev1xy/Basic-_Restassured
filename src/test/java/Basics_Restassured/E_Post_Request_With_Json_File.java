package Basics_Restassured;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class E_Post_Request_With_Json_File 
{
public static void main(String[] args) throws FileNotFoundException 
{
File f=new File("../Danger_Basics_Restassured/inputRequestPayload.json"); // Establish Connection 
FileInputStream fi=new FileInputStream(f); // creating the object of stream
JSONTokener js=new JSONTokener(fi); // creating the object of tokener
JSONObject ob=new JSONObject(js); // creating the object of jsonobject

System.out.println("Request body data is ");
System.out.println(ob.toString());
Response res=
given()
.contentType(ContentType.JSON)
.body(ob.toString())
.when()
.post("http://localhost:3000/DevopsStudents");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());
}
}
