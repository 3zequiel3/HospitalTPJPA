package Hospital;
import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDate;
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
public class Medicamento extends Base{
    @EqualsAndHashCode.Include
    private String nombre;    private String droga;
    private int pesoEnGramos;

    @ManyToMany(mappedBy = "medicamentos", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    List<Paciente> pacientes= new ArrayList<>();

    public void agregarPaciente(Paciente paciente){
        this.pacientes.add(paciente);
        paciente.getMedicamentos().add(this);
    }
    public void eliminarPaciente(Paciente paciente){
        this.pacientes.remove(paciente);
        paciente.getMedicamentos().remove(this);
    }
    public String medicamentoNombre(){
        return "\tMedicamento: " + nombre + " (Droga: " + droga + ", Peso en gramos: " + pesoEnGramos + ")\n";
    }
}
