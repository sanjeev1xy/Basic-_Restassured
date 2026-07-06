/*
package Basics_Restassured;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class H_Post_Reqest_With_Body_Data_Using_POJO_Inner_Outer_Class_Array 
{
public static void main(String[] args) 
{
	

H_Address_Information_outer_class[] address1=new H_Address_Information_outer_class[2]; //declared
address1[0]=new H_Address_Information_outer_class(); //1st object

address1[0].setLandmark("primary Address");
address1[0].setSector("Sector23");
address1[0].setWardNo("ward14");

address1[1]=new H_Address_Information_outer_class(); //2nd object
address1[1].setLandmark("Secondary Address");
address1[1].setSector("Sector23");
address1[1].setWardNo("ward14");

H_Basic_Information_Inner_Class basic=new H_Basic_Information_Inner_Class();
basic.setFiratName("DC");
basic.setLastName("Channa");
basic.setId("D123");
basic.setDesigation("STL");
basic.setAddress(address1);

Response res=
given()
.contentType(ContentType.JSON)
.body(basic)
.when()
.post("http://localhost:3000/EmployessInformations");

System.out.println("Status code is ");
System.out.println(res.statusCode());

System.out.println("response body data is");
System.out.println(res.asString());

}	
}
*/