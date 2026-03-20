package production_system_prototype.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import production_system_prototype.dto.CreateProductDTO;
import production_system_prototype.dto.UpdateProductDTO;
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

    private LifecycleStatus lifecycleStatus = LifecycleStatus.ACTIVE;

    @Column(columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private Instant deletedAt;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    @Setter(AccessLevel.NONE)
    private Set<ProductionOrder> productionOrders = new HashSet<>();

    public Product(String code, CreateProductDTO dto){
        setAttributes(dto, code);
        this.code = code;
    }

    public void setAttributes(CreateProductDTO dto, String code){
        validate(dto);

        this.name = dto.name();
        this.description = dto.description();
        this.unit = dto.unit();
    }

    public void validate(CreateProductDTO dto){
        if(dto.name().isEmpty() || dto.name().isBlank()){
            throw new RuntimeException("O nome do produto é necessário para sua criação.");
        }

        if(this.description != null && dto.description() == null){
            throw new RuntimeException("Não é possível remover uma descrição já definida.");
        }

        if(dto.unit() == null){
            throw new RuntimeException("O nome do produto é necessário para sua criação.");
        }
    }

    public void update(UpdateProductDTO dto){
        if(dto.isEmpty()) return;

        if(dto.name() != null){
            this.name = dto.name();
        }

        if(dto.description() != null){
            this.description = dto.description();
        }

        if(dto.unit() != null){
            this.unit = dto.unit();
        }
    }

    public void delete(){
        if(!this.productionOrders.isEmpty()){
            throw new RuntimeException(
                    String.format(
                            "Produto de código \"%s\" possui ordens de produção associados e não pode ser removido para preservar histórico do " +
                                    "sistema.",
                            code
                    )
            );
        }

        this.setLifecycleStatus(LifecycleStatus.DELETED);
        this.setDeletedAt(Instant.now());
    }
}
