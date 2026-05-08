package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUsersTest {

    @BeforeClass
    public void setup(){
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test
    public void getUsersTest(){

        Response response =
                given()
                        .log().all()
                        .header("x-api-key","free_user_3DPAYJIg6yEM936RMsZBdcbWwzi")
                .when()
                        .get("/api/users?page=2")

                .then()
                        .log().all()
                        .statusCode(200)
                        .body("page", equalTo(2))
                        .body("data[0].first_name", notNullValue())
                        .body("data.size()", greaterThan(0))

                        .extract().response();
    }
}
