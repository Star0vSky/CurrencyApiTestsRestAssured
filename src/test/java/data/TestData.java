package data;

import java.util.HashMap;
import java.util.Map;

public class TestData {

    public static Map<String, String> liveEndpoint() {
        return new HashMap<>();
    }

    public static Map<String, String> liveSourceAndCurrencies() {
        Map<String, String> params = new HashMap<>();
        params.put("source", "USD");
        params.put("currencies", "CAD,EUR,RUB,ILS");
        return params;
    }

    public static Map<String, String> invalidCurrency() {
        String currency = "FDS";
        Map<String, String> params = new HashMap<>();
        params.put("currencies", currency);
        return params;
    }

    public static Map<String, String> invalidSource() {
        String source = "FDS";
        Map<String, String> params = new HashMap<>();
        params.put("source", source);
        return params;
    }

    public static String historicalDate() {
        return "2015-10-11";
    }

    public static Map<String, String> historicalDateCurrencies() {

        Map<String, String> params = new HashMap<>();
        params.put("date", historicalDate());
        return params;
    }

    public static Map<String, String> historicalEuroOldDate() {

        String oldDate = "1998-10-11";

        Map<String, String> params = new HashMap<>();
        params.put("date", oldDate);
        params.put("currencies", "EUR");
        return params;
    }

    public static Map<String, String> historicalInvalidDate(){

        String wrongDate = "2018-14-15";

        Map<String, String> params = new HashMap<>();
        params.put("date", wrongDate);
        return params;
    }

    public static Map<String, String> historicalNoDate(){
        return new HashMap<>();
    }

}
