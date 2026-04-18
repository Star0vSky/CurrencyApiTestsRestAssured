package api;

import config.Consts;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class CurrencyApi {

    public static Response getLive(RequestSpecification request, Map<String, String> params){
        return request
                .queryParams(params)
                .when()
                .get(Consts.LIVE_ENDPOINT);

    }

    public  static Response getLiveNoPass(){
        // request without API key (negative test)
        return RestAssured.given()
                .baseUri(Consts.BASE_URL)
                .when()
                .get(Consts.LIVE_ENDPOINT);
    }

    public static Response getLiveInvalidPass(){
        // request with wrong API key (negative test)
        return RestAssured.given()
                .baseUri(Consts.BASE_URL)
                .header(Consts.ACCESS_KEY_HEADER, Consts.WRONG_ACCESS_KEY)
                .when()
                .get(Consts.LIVE_ENDPOINT);
    }

    public static Response getHistorical(RequestSpecification request, Map<String, String> params) {
        return request
                .queryParams(params)
                .when()
                .get(Consts.HISTORICAL_ENDPOINT);
    }


    public static Response getInvalidEndpoint(RequestSpecification request){
        return request
                .when()
                .get(Consts.WRONG_ENDPOINT);
    }
}
