/*In Restassured API find name and product

	                 {
		  "orderId": 1,

		  "customer": {"name":"John", "email":"john@example.com"},

		  "items": [

		    {"product":"Laptop", "qty":1},

		    {"product":"Mouse", "qty":2}

		  ]
		}*/

package Interview_Questions;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.*;

public class Find_Name_And_Product 
{
    public static void main(String[] args) 
    {
        // Step 1: Send GET request (FULL URL example)
        Response res = 
        		 given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/orders/1")
                .then()
                .extract()
                .response();

        // Step 2: Convert response to JsonPath
        JsonPath js = res.jsonPath();

        // Step 3: Get Customer Name
        String name = js.getString("customer.name");
        System.out.println("Customer Name: " + name);

        // Step 4: Get all product names from items array
        List<String> products = js.getList("items.product");

        System.out.println("Products List: " + products);

        // Step 5: Print products one by one
        for (String product : products) 
        {
            System.out.println("Product: " + product);
        }
    }
}