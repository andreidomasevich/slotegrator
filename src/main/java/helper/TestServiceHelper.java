package helper;

import dto.PlayerRequestDTO;
import io.qameta.allure.Step;
import org.apache.commons.lang3.RandomStringUtils;

import static io.restassured.RestAssured.given;

public class TestServiceHelper {
    @Step("Создаем игрока")
    public static PlayerRequestDTO createPlayer(String currencyCode, String email, String name, String passwordChange, String passwordRepeat, String surname, String username) {
        return PlayerRequestDTO.builder()
                .currencyCode(currencyCode)
                .email(email)
                .name(name)
                .passwordChange(passwordChange)
                .passwordRepeat(passwordRepeat)
                .surname(surname)
                .username(username)
                .build();
    }

    @Step("Создаем игрока")
    public static PlayerRequestDTO createPlayer() {
        String currencyCode = "EUR";
        String email = RandomStringUtils.randomAlphanumeric(10)+"@gmail.com";
        String name = RandomStringUtils.randomAlphabetic(10);
        String passwordChange = RandomStringUtils.randomAlphanumeric(10);
        String passwordRepeat = RandomStringUtils.randomAlphanumeric(10);
        String surname = RandomStringUtils.randomAlphabetic(10);
        String username = RandomStringUtils.randomAlphabetic(10);
        return PlayerRequestDTO.builder()
                .currencyCode(currencyCode)
                .email(email)
                .name(name)
                .passwordChange(passwordChange)
                .passwordRepeat(passwordRepeat)
                .surname(surname)
                .username(username)
                .build();
    }
}
