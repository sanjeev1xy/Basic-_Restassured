package Basics_Restassured;

import static io.restassured.RestAssured.given;

import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class I_Extracting_Parsing_Response_Using_Org_Json_Library 
{
public static void main(String[] args) 
{
	Response res=
			given()
			.contentType(ContentType.JSON)
			.when()
			.get("http://localhost:3000/APIStudents");
	
			//System.out.println(res.asString()); //find API response
			
           /*
            //1.how to extract/parsing single data 
            JSONArray respenseData=new JSONArray(res.asString());
           JSONObject objectData=respenseData.getJSONObject(0);
           System.out.println(objectData.get("lastname"));
           */
			
			//2.how to Extract/parsing all id value from response
			/*
			JSONArray responseData=new JSONArray(res.asString());
			int length=responseData.length();
			for(int i=0;i<length;i++)
			{
				JSONObject ob=responseData.getJSONObject(i);
				System.out.println(ob.get("id"));
			}
			*/
	
	//3.how extract/parse all the key-values of an object
	/*
	JSONArray responseData=new JSONArray(res.asString());
	JSONObject ob=responseData.getJSONObject(0);
	Set<String>allKeys=ob.keySet();
	for(String s:allKeys)
	{
		System.out.println("Key is "+s);
		System.out.println("Value is "+ob.get(s));
	}
	*/
	
	//4.how to extract/parse all the objects +key-values
	
	JSONArray responseData=new JSONArray(res.asString());
	int length=responseData.length();
	for(int i=0;i<length;i++)
	{
		JSONObject ob=responseData.getJSONObject(i);
		Set<String>allkeys=ob.keySet();
		for(String s:allkeys)
		{
			System.out.println("key is "+s);
			System.out.println("value is "+ob.get(s));
		}
	}
}
}
