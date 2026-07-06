package Interview_Questions;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.*;

public class Find_any_ID 
{
    public static void main(String[] args) 
    {
        // Step 1: Send GET request (Full URL + Content Type)
        Response res = 
        		given()
                .contentType(ContentType.JSON)
                .when()
                //.get("http://localhost:3000/users")
                .get("http://localhost:3000/APIStudents")
                .then()
                .extract()
                .response();

        // Step 2: Convert response to JsonPath
        JsonPath js = res.jsonPath();

        // Step 3: Get all IDs
        List<Integer> idList = js.getList("id");

        // Step 4: Print all IDs
        System.out.println("All IDs: " + idList);

        // Step 5: Get first ID
        int firstId = idList.get(0);
        System.out.println("First ID: " + firstId);

        // Step 6: Get last ID
        int lastId = idList.get(idList.size() - 1);
        System.out.println("Last ID: " + lastId);
    }
}