package tests.error;

import api.CurrencyApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class ErrorHandlingTests extends base.BaseTest {

    @Test
    public void wrongEndpointTest() {
        Response response = CurrencyApi.getInvalidEndpoint(request);
        response
                .then()
                .statusCode(404)
                .body("success", equalTo(false))
                .body("error.code", equalTo(103))
                .body("error.info", containsString("This API Function does not exist."));

    }

}
