package nje.hu.townsapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "populations")
@Getter
@Setter
@NoArgsConstructor
public class Population {

    @EmbeddedId
    private PopulationId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("townid")
    @JoinColumn(name = "townid", nullable = false)
    private Town town;

    @Column(nullable = false)
    private Integer women;

    @Column(nullable = false)
    private Integer total;
}
