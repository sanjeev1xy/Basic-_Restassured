package Interview_Questions;

import static io.restassured.RestAssured.*;
import org.json.JSONArray;
import org.json.JSONObject;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Parse_JSON_Response_and_get_all_ID
{
    public static void main(String[] args)
    {
        Response res =
                given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/APIStudents");

        System.out.println("Status Code : " + res.getStatusCode());

        JSONArray jsonArray = new JSONArray(res.asString());

        for(int i = 0; i < jsonArray.length(); i++)
        {
            JSONObject obj = jsonArray.getJSONObject(i);

            String id = obj.getString("id");

            System.out.println("ID : " + id);
        }
    }
}