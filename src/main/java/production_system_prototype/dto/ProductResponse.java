package production_system_prototype.dto;

import production_system_prototype.model.Product;
import production_system_prototype.model.enums.MeasurementUnit;

import java.util.Set;

public record ProductResponse(
        Long id,
        String code,
        String name,
        String description,
        MeasurementUnit unit
) {
    public static ProductResponse fromEntity(Product product){
        return new ProductResponse(
                product.getId(),
                product.getCode(),
                product.getName(),
                product.getDescription(),
                product.getUnit()
        );
    }
}
