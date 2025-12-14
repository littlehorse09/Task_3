package methods;

import static io.restassured.RestAssured.given;

import constants.Constants;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserMethods {

    @Step("Получение токена пользователя")
    public static String getUserToken(String email, String password) {
        Response response = given()
                .baseUri(Constants.BASE_URL)
                .contentType(ContentType.JSON)
                .body("{\"email\": \"" + email + "\", \"password\": \"" + password + "\"}")
                .when()
                .post(Constants.USER_LOGIN);
        System.out.println("LOGIN STATUS: " + response.statusCode());
        System.out.println("LOGIN BODY: " + response.body().asString());

        if (response.statusCode() == 200) {
            return response.jsonPath().getString("accessToken");
        }
        throw new RuntimeException("Login failed: " + response.statusCode());
    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .baseUri(Constants.BASE_URL)
                .header("Authorization", accessToken)
                .when()
                .delete(Constants.USER);
    }
}
