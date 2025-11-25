package dto;

import helper.ToJson;
import io.qameta.allure.internal.shadowed.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PlayerRequestDTO implements ToJson {
    @JsonProperty("currency_code")
    private String currencyCode;
    private String email;
    private String name;
    private String passwordChange;
    private String passwordRepeat;
    private String surname;
    private String username;
}
