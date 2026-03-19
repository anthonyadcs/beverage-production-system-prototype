package production_system_prototype.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import production_system_prototype.model.enums.ProductionOrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_production_orders")
@NoArgsConstructor
@Getter
@Setter
public class ProductionOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false, unique = true)
    private Long id;

    @Column(length = 100, unique = true, nullable = false)
    private String code;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductionOrderStatus status;

    @Column(nullable = false)
    private LocalDateTime plannedStartDate;

    private Instant actualStartDate;

    @Column(nullable = false)
    private LocalDateTime plannedEndDate;

    private Instant actualEndDate;

    //RELAÇÃO INICIAL, COM APENAS UMA MÁQUINA POR PRODUÇÃO. FUTURA IMPLEMENTAÇÃO DE 'PRODUCTIONSTEP' EM VISTA.
    @ManyToOne
    @JoinColumn(name = "machine_id")
    @Column(nullable = false)
    private Machine machine;

    @ManyToOne
    @JoinColumn(name = "product_id")
    @Column(nullable = false)
    private Product product;
}
