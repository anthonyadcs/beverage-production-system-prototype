package production_system_prototype.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import production_system_prototype.model.enums.MeasurementUnit;

public record CreateProductDTO(
        @NotBlank(message = "O nome é obrigatório e não pode estar em branco.")
        String name,

        String description,

        @NotNull(message = "A unidade de medida é obrigatória.")
        MeasurementUnit unit
) {}
