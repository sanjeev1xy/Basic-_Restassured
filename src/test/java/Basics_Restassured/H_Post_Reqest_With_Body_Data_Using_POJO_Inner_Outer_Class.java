package Basics_Restassured;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class H_Post_Reqest_With_Body_Data_Using_POJO_Inner_Outer_Class 
{
public static void main(String[] args) 
{
	

H_Address_Information_outer_class address=new H_Address_Information_outer_class();
address.setLandmark("Sector 23 Market");
address.setSector("23");
address.setWardNo("ward14");

H_Basic_Information_Inner_Class basic=new H_Basic_Information_Inner_Class();
basic.setFiratName("DC");
basic.setLastName("Channa");
basic.setId("D123");
basic.setDesigation("STL");
basic.setAddress(address);

Response res=
given()
.contentType(ContentType.JSON)
.body(basic)
.when()
//.post("http://localhost:3000/EmployessInformations");
.post("http://localhost:3000/APIStudents");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());

}	
}
