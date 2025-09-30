package Hospital;
import lombok.*;
import jakarta.persistence.*;



@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)

public class HistoriaClinica extends Base{
    private String descripcion;
    @OneToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Paciente paciente;
}
