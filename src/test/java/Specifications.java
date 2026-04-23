import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Specifications {

        public static RequestSpecification requestSpec() {
            return new RequestSpecBuilder()
                    .setBaseUri("https://postman-echo.com")
                    .build();
        }

        public static ResponseSpecification responseSpec200() {
            return new ResponseSpecBuilder()
                    .expectStatusCode(200)
                    .build();
        }
}
