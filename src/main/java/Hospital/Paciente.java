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
public class Paciente extends Base{
    @EqualsAndHashCode.Include
    private int DNI;
    private String nombre;
    private String apellido;
    private int edad;
    private String obraSocial;
    private LocalDate fechaNacimiento;
    private char sexo;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    List<Consulta> consultas = new ArrayList<>();

    @OneToOne(
            mappedBy = "paciente",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private HistoriaClinica historiaClinica;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinTable(
            name = "paciente_medicamento",
            joinColumns = @JoinColumn(name = "paciente_id"),
            inverseJoinColumns = @JoinColumn(name = "medicamento_id")
    )
    @Builder.Default
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private List<Medicamento> medicamentos = new ArrayList<>();

    //Medicamentos
    public void addMedicamento(Medicamento medicamento) {
        this.medicamentos.add(medicamento);
        medicamento.getPacientes().add(this);
    }
    public void removeMedicamento(Medicamento medicamento) {
        this.medicamentos.remove(medicamento);
        medicamento.getPacientes().remove(this);
    }
    public String mostrarMedicamentos() {
        if (medicamentos.isEmpty()) {
            return "No hay medicamentos asociados.";
        }
        StringBuilder sb = new StringBuilder("");
        for (Medicamento medicamento : medicamentos) {
            sb.append(medicamento.medicamentoNombre());
        }
        return sb.toString();
    }
    //Consultas
    public void addConsulta(Consulta consulta) {
        this.consultas.add(consulta);
        consulta.setPaciente(this);
    }
    public void removeConsulta(Consulta consulta) {
        this.consultas.remove(consulta);
        consulta.setPaciente(null);
    }
}
