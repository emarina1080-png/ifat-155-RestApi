package steps;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class RateStep {
    public String getResponse(){
        return given()
                .log().all()
                .when()
                .get("https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=USD&type=nrbt")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .body().asString();
    }
}
