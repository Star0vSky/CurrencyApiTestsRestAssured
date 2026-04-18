package tests.historical;

import api.CurrencyApi;
import config.Consts;
import data.TestData;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class HistoricalCurrencyTests extends base.BaseTest {

    @Test
    public void historicalWithDateCurrenciesTest() {

        Response response = CurrencyApi.getHistorical(request, TestData.historicalDateCurrencies());

        response
                .then()
                .statusCode(200)
                .body("source", equalTo("USD"))
                .body(Consts.USD_CAD, greaterThan(0f))
                .body(Consts.USD_EUR, greaterThan(0f))
                .body(Consts.USD_RUB, greaterThan(0f))
                .body(Consts.USD_NIS, greaterThan(0f))
                .body("success", equalTo(true))
                .body("historical", equalTo(true))
                .body("date", equalTo(TestData.historicalDate()));
    }

    @Test
    public void historicalWithEuroOldDateTest() {

        Response response = CurrencyApi.getHistorical(request, TestData.historicalEuroOldDate());

        response
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("error.code", equalTo(106))
                .body("error.info", containsString("Your query did not return"));
    }

    @Test
    public void historicalWithInvalidDateTest() {

        Response response = CurrencyApi.getHistorical(request, TestData.historicalInvalidDate());

        response
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("error.code", equalTo(302))
                .body("error.info", containsString("You have entered an invalid date."));

    }

    @Test
    public void historicalWithNoDateTest() {

        Response response = CurrencyApi.getHistorical(request, TestData.historicalNoDate());

        response
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("error.code", equalTo(301))
                .body("error.info", containsString("You have not specified a date"));
    }

}
