package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.RestAssured.given;

public class BaseTest {

    protected RequestSpecification request;

    @BeforeAll
    static void setupLogging(){
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

    }

    @BeforeEach
    void setupRequest(){
        request = given()
                .baseUri(config.Consts.BASE_URL)
                .header(config.Consts.ACCESS_KEY_HEADER, config.Consts.ACCESS_KEY);
    }

}
