package Basics_Restassured;

import static io.restassured.RestAssured.given;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class D_Post_Request_With_In_Form_of_Array_Json_Using_OrgJson 
{
public static void main(String[] args) 
{
JSONObject innerObject=new JSONObject();
innerObject.put("houseNo", "291812");
innerObject.put("Sector", "2312");
innerObject.put("Landmark", "Near sector 234");
innerObject.put("type", "Primary Address");

JSONObject innerObject1=new JSONObject();
innerObject1.put("houseNo", "29181234");
innerObject1.put("Sector", "231234");
innerObject1.put("Landmark", "Near sector 23456");
innerObject1.put("type", "Secondary Address");

JSONArray array=new JSONArray();
array.put(0,innerObject);
array.put(1,innerObject1);

JSONObject outerObject=new JSONObject();
outerObject.put("firstname", "DCC");
outerObject.put("lastname", "Channa12");
outerObject.put("id", "dcdcdcdcdcdc");
outerObject.put("desigation", "SSTL");
outerObject.put("Address", array);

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
