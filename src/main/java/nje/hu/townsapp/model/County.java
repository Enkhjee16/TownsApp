package nje.hu.townsapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "counties")
@Getter
@Setter
@NoArgsConstructor
public class County {

    @Id
    private Integer id;

    private String cname;
}
