package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import helper.ToJson;
import io.qameta.allure.internal.shadowed.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PlayerResponseDTO implements ToJson {
    // По документации int, в ответе приходит String, не пройдет тест с соответствием ответа схеме после сохдания игрока.
    // Оставил String для выполнения сортировки в последующих шагах
    @JsonAlias("_id")
    private String id;
    private String email;
    private String name;
    private String surname;
    private String username;
}
