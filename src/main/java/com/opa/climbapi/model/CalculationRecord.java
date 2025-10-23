package com.opa.climbapi.model;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "calculation_records")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CalculationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "total_calories", nullable = false)
    private Double totalCalories;
    @Column(name = "total_weight", nullable = false)
    private Double totalWeight;
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    @JoinTable(
            name = "calculation_records_selected_items",
            joinColumns = @JoinColumn(name = "calculation_record_id"),
            inverseJoinColumns = @JoinColumn(name = "selected_items_id")
    )
    private List<Item> selectedItems;
}
