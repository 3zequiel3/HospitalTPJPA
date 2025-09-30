package DTO;

import Hospital.Consulta;
import Hospital.Paciente;

import java.util.List;

public record PacienteDTO(Long id,String nombre, String apellido, int edad, List<Consulta> consultas, int DNI, String obraSocial, char sexo, String historiaClinica) {
    public static PacienteDTO fromEntity(Paciente paciente) {
        PacienteDTO pacienteDTO;
        if (paciente != null) {
            pacienteDTO = new PacienteDTO(
                    paciente.getId(),
                    paciente.getNombre(),
                    paciente.getApellido(),
                    paciente.getEdad(),
                    paciente.getConsultas(),
                    paciente.getDNI(),
                    paciente.getObraSocial(),
                    paciente.getSexo(),
                    paciente.getHistoriaClinica() != null ? paciente.getHistoriaClinica().getDescripcion() : null
            );
        } else {
            pacienteDTO = null;
        }
        return pacienteDTO;
    }
    @Override
    public String toString() {
        String pacienteInfo = String.format("""
                Paciente: %s %s
                DNI: %d
                Obra Social: %s
                """, nombre, apellido, DNI, obraSocial);
        return pacienteInfo;
    }

    public static String toStringConsultas(Paciente paciente) {
        if (paciente == null) return "Paciente no encontrado";
        String descripcion = (paciente.getHistoriaClinica() != null)
                ? paciente.getHistoriaClinica().getDescripcion()
                : "No tiene historia clínica";
        String pacienteInfo = String.format("""
            Paciente: %s %s
            Historia Clinica: %s
            """, paciente.getNombre(), paciente.getApellido(), descripcion);
        return pacienteInfo;
    }
    public static String toStringMedicamentos(Paciente paciente) {
        if (paciente == null) return "Paciente no encontrado";
        String pacienteInfo = String.format("""
                Paciente: %s %s
                Medicamentos:
                %s
                """, paciente.getNombre(),paciente.getApellido(), paciente.mostrarMedicamentos());
        return pacienteInfo;
    }
}
