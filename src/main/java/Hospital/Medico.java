package Hospital;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Medico extends Base{
    private String nombre;
    private String apellido;
    private int edad;
    private String especialidad;
    @EqualsAndHashCode.Include
    private String matricula;

    @OneToMany(mappedBy = "medico",cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private List<Consulta> consultas = new ArrayList<>();
}
