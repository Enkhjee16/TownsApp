package nje.hu.townsapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "towns")
@Getter
@Setter
@NoArgsConstructor
public class Town {

    @Id
    private Integer id;

    private String tname;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "countyid", nullable = false)
    private County county;

    @Column(name = "countyseat", nullable = false)
    private boolean countySeat;

    @Column(name = "countylevel", nullable = false)
    private boolean countyLevel;
}
