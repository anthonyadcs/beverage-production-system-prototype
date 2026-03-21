package production_system_prototype.dto.request;

import production_system_prototype.model.enums.MeasurementUnit;

public record UpdateProductDTO(
        String name,
        String description,
        MeasurementUnit unit) {
    public boolean isEmpty() {
        return name == null && description == null && unit == null;
    }
}
