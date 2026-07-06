package Basics_Restassured;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

import org.json.JSONObject;
import org.json.JSONTokener;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class F_Extracting_Parsing_Data_Variable_Name 
{
public static void main(String[] args) throws FileNotFoundException 
{
/*
System.out.println("Please enter id value");
Scanner obj=new Scanner(System.in);
String idValue=obj.next();
*/

//For random number creation id is comment out Scanner class code
	Random r=new Random();
	Integer value=r.nextInt();
	String idValue=value.toString();
	
File f=new File("../Danger_Basics_Restassured/F_InputRequestPayload.json");
FileInputStream fi=new FileInputStream(f);
JSONTokener js=new JSONTokener(fi);
JSONObject ob=new JSONObject(js);

String bodyData=ob.toString();
bodyData=bodyData.replaceAll(Pattern.quote("{{id}}"), idValue);

System.out.println("After replacement ");
System.out.println(bodyData);

Response res=
given()
.contentType(ContentType.JSON)
.body(bodyData)
.when()
.post("*");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());

}
}
