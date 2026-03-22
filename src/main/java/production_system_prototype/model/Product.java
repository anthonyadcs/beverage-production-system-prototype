package production_system_prototype.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import production_system_prototype.dto.request.CreateProductDTO;
import production_system_prototype.dto.request.UpdateProductDTO;
import production_system_prototype.exception.InvalidArgumentException;
import production_system_prototype.exception.InvalidResourceStateException;
import production_system_prototype.model.enums.LifecycleStatus;
import production_system_prototype.model.enums.MeasurementUnit;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false, unique = true)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(length = 100, unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private String code;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MeasurementUnit unit;

    @Column(nullable = false, updatable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    @Setter(AccessLevel.NONE)
    @CreationTimestamp
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LifecycleStatus lifecycleStatus = LifecycleStatus.ACTIVE;

    @Column(columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private Instant deletedAt;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    @Setter(AccessLevel.NONE)
    private Set<ProductionOrder> productionOrders = new HashSet<>();

    public Product(String code, CreateProductDTO dto){
        validateCreate(dto);

        setAttributes(dto);
        this.code = code;
    }

    public void update(UpdateProductDTO dto){
        if(dto.isEmpty()){
            throw new InvalidArgumentException("Nenhum campo foi fornecido para atualização.");
        }

        setAttributes(dto);
    }

    public void delete(){
        if(!this.productionOrders.isEmpty()){
            throw new InvalidResourceStateException(
                    String.format(
                            "Produto com código \"%s\" não pode ser descontinuado pois possui ordens de produção associadas.",
                            code
                    )
            );
        }

        this.setLifecycleStatus(LifecycleStatus.DISCONTINUED);
        this.setDeletedAt(Instant.now());
    }

    private void validateCreate(CreateProductDTO dto){
        if(dto.name().isEmpty() || dto.name().isBlank()){
            throw new RuntimeException("O nome do produto é necessário para sua criação.");
        }

        if(dto.unit() == null){
            throw new RuntimeException("O nome do produto é necessário para sua criação.");
        }
    }

    private void setAttributes(Object dto){
        if(dto instanceof CreateProductDTO(String nameDTO, String descriptionDTO, MeasurementUnit unitDTO)){
            this.name = nameDTO;
            this.description = descriptionDTO;
            this.unit = unitDTO;
        } else if(dto instanceof UpdateProductDTO(String nameDTO, String descriptionDTO, MeasurementUnit unitDTO)){
            if(nameDTO != null) this.name = nameDTO;
            if(descriptionDTO != null) this.description = descriptionDTO;
            if(unitDTO != null) this.unit = unitDTO;
        } else {
            throw new RuntimeException("Os dados de entrada fornecidos são inválidos para esta operação.");
        }
    }
}
