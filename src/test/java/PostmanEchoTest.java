import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static io.restassured.config.EncoderConfig.encoderConfig;
import static io.restassured.config.RestAssuredConfig.config;

public class PostmanEchoTest {

    @Test
    public void testGetRequest() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .when()
                .get("/get?foo1=bar1&foo2=bar2");

        response.then().spec(Specifications.responseSpec200());

        assertEquals("bar1", response.jsonPath().getString("args.foo1"));
        assertEquals("bar2", response.jsonPath().getString("args.foo2"));
    }

    @Test
    public void testPostFormData() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .config(config().encoderConfig(
                        encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)
                ))
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post");

        response.then().spec(Specifications.responseSpec200());

        assertEquals("bar1", response.jsonPath().getString("form.foo1"));
        assertEquals("bar2", response.jsonPath().getString("form.foo2"));
    }

    @Test
    public void testPostRawText() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .body("This is expected to be sent back as part of response body.")
                .when()
                .post("/post");

        response.then().spec(Specifications.responseSpec200());
        assertEquals(
                "This is expected to be sent back as part of response body.",
                response.jsonPath().getString("data")
        );
    }

    @Test
    public void testPutRequest() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .body("This is expected to be sent back as part of response body.")
                .when()
                .put("/put");

        response.then().spec(Specifications.responseSpec200());
        assertEquals(
                "This is expected to be sent back as part of response body.",
                response.jsonPath().getString("data"));

    }

    @Test
    public void testPatchRequest() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .body("This is expected to be sent back as part of response body.")
                .when()
                .patch("/patch");

        response.then().spec(Specifications.responseSpec200());
        assertEquals(
                "This is expected to be sent back as part of response body.",
                response.jsonPath().getString("data"));

    }

    @Test
    public void testDeleteRequest() {
        Response response = given()
                .spec(Specifications.requestSpec())
                .body("This is expected to be sent back as part of response body.")
                .when()
                .delete("/delete");

        response.then().spec(Specifications.responseSpec200());
        assertEquals(
                "This is expected to be sent back as part of response body.",
                response.jsonPath().getString("data"));
    }
}