package tests.live;

import api.CurrencyApi;
import config.Consts;
import data.TestData;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class LiveCurrencyTests extends base.BaseTest {

    @Test
    public void liveEndpointTest() {

        Response response = CurrencyApi.getLive(request, TestData.liveEndpoint());

        response
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("source", equalTo("USD"))
                .body("timestamp", notNullValue());

    }

    @Test
    public void liveWithDefaultCurrenciesTest() {

        Response response = CurrencyApi.getLive(request, TestData.liveSourceAndCurrencies());

        response
                .then()
                .statusCode(200)
                .body(Consts.USD_CAD, greaterThan(0f))
                .body(Consts.USD_EUR, greaterThan(0f))
                .body(Consts.USD_RUB, greaterThan(0f))
                .body(Consts.USD_NIS, greaterThan(0f))
                .body("success", equalTo(true));
    }

    @Test
    public void liveWithInvalidCurrencyTest() {

        Response response = CurrencyApi.getLive(request, TestData.invalidCurrency());
        response
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("error.code", equalTo(202))
                .body("error.info", containsString("You have provided one or more invalid Currency Codes."));
    }

    @Test
    public void liveWithInvalidSourcesTest() {

        Response response = CurrencyApi.getLive(request, TestData.invalidSource());
        response
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("error.code", equalTo(201))
                .body("error.info", containsString("You have supplied an invalid Source Currency."));

    }

    @Test
    public void liveWithNoAccessKeyTest() {
        Response response = CurrencyApi.getLiveNoPass();
        response
                .then()
                .statusCode(401)
                .body("message", containsString("No API key"));
    }

    @Test
    public void liveWithInvalidAccessKeyTest() {
        Response response = CurrencyApi.getLiveInvalidPass();
        response
                .then()
                .statusCode(401)
                .body("message", containsString("Invalid authentication"));
    }

}
