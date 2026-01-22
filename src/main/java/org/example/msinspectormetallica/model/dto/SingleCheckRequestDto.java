package org.example.msinspectormetallica.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Builder
@Getter
@Setter
public class SingleCheckRequestDto {

    @NotNull
    private UUID extId;                     // ИД клиента на стороне банка который делает нам запросы

    @NotBlank
    private String personLastName;          // Фамилия

    @NotBlank
    private String personFirstName;         // Имя

    @NotBlank
    private String personMiddleName;        // Отчетство

    @NotBlank
    private String docSeriesNo;             // Серия документа

    @NotBlank
    private String docNo;                  // Номер документа
}
