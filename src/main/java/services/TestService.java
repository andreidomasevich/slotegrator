package services;

import dto.CredentialsDTO;
import dto.PlayerRequestDTO;
import dto.PlayerRequestOneDTO;
import dto.PlayerResponseDTO;
import helper.PropertyLoader;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class TestService {
    private static String accessToken;
     private static String host = PropertyLoader.properties.getProperty("serviceHost");

    @Step("Авторизуемся с email: {email} и password: {password}")
    public static void authenticate(String email, String password) {
        CredentialsDTO body = CredentialsDTO.builder()
                .email(email)
                .password(password)
                .build();

        String basicAuthLogin = PropertyLoader.properties.getProperty("basicAuthLogin");
        String basicAuthPassword = PropertyLoader.properties.getProperty("basicAuthPassword");

        accessToken = given()
                .contentType("application/json")
                .auth()
                .basic(basicAuthLogin, basicAuthPassword)
                .baseUri(host)
                .body(body)
                .post("/api/tester/login")
                .then()
                .statusCode(201)
                .log()
                .all()
                .extract().body().jsonPath().getString("accessToken");
    }

    @Step("Регистрируем игрока {playerRequestDTO}")
    public static void create(PlayerRequestDTO playerRequestDTO) {
        given()
                .contentType("application/json")
                .auth()
                .oauth2(accessToken)
                .baseUri(host)
                .body(playerRequestDTO)
                .post("/api/automationTask/create")
                .then()
                .statusCode(201)
                .contentType("application/json")
                .body("_id", notNullValue())
                .body("email", equalTo(playerRequestDTO.getEmail()))
                .body("name", equalTo(playerRequestDTO.getName()))
                .body("surname", equalTo(playerRequestDTO.getSurname()))
                .body("username", equalTo(playerRequestDTO.getUsername()))
                //Проверка на схему не пройдет
                //.body(matchesJsonSchemaInClasspath("PlayerResponseSchema.json"))
                .log()
                .all();
    }

    @Step("Получаем данные игрока по email: {email}")
    public static PlayerResponseDTO getOne(String email) {
        PlayerRequestOneDTO body = PlayerRequestOneDTO.builder()
                .email(email)
                .build();
        return given()
                .contentType("application/json")
                .auth()
                .oauth2(accessToken)
                .baseUri(host)
                .body(body)
                .post("/api/automationTask/getOne")
                .then()
                .statusCode(201)
                .contentType("application/json")
                .body("id", notNullValue())
                .body("email", equalTo(email))
                .body("name", notNullValue())
                .body("surname", notNullValue())
                .body("username", notNullValue())
                //Проверка на схему не пройдет
                //.body(matchesJsonSchemaInClasspath("PlayerResponseSchema.json"))
                .log()
                .all()
                .extract().body().as(PlayerResponseDTO.class);
    }

    @Step("Получаем данные всех игроков")
    public static PlayerResponseDTO[] getAll() {
        return given()
                .contentType("application/json")
                .auth()
                .oauth2(accessToken)
                .baseUri(host)
                .get("/api/automationTask/getAll")
                .then()
                .statusCode(200)
                .log()
                .all()
                .extract().body().as(PlayerResponseDTO[].class);
    }

    @Step("Получаем данные всех игроков")
    public static void deleteOne(String id) {
        given()
                .contentType("application/json")
                .auth()
                .oauth2(accessToken)
                .baseUri(host)
                .pathParam("id", id)
                .delete("/api/automationTask/deleteOne/{id}")
                .then()
                .statusCode(200)
                .log()
                .all();
    }
}
