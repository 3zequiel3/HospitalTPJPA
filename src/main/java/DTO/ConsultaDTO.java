package DTO;

import Hospital.Consulta;

import java.time.LocalDate;

public record ConsultaDTO(
        Long id,
        LocalDate fecha,
        String diagnostico,
        String medicoNombre,
        String pacienteNombre
) {
    public static ConsultaDTO fromEntity(Consulta consulta) {
        return new ConsultaDTO(
                consulta.getId(),
                consulta.getFecha(),
                consulta.getDiagnostico(),
                consulta.getMedico() != null ? consulta.getMedico().getNombre() : null,
                consulta.getPaciente() != null ? consulta.getPaciente().getNombre() : null
        );
    }
    @Override
    public String toString() {
        String consultas = String.format("""
                Consulta ID: %d
                Fecha: %s
                Diagnostico: %s
                Medico: %s
                Paciente: %s
                """, id, fecha, diagnostico, medicoNombre != null ? medicoNombre : "No asignado", pacienteNombre != null ? pacienteNombre : "No asignado");
        return consultas;
    }
    public static String toStringPacienteConsulta(Consulta consulta) {
        if(consulta == null) return "Consulta no existente";
        String consultaInfo = String.format("""
                Fecha: %s
                Paciente: %s %s
                Diagnostico: %s
                """, consulta.getFecha(),consulta.getPaciente().getNombre(), consulta.getPaciente().getApellido(), consulta.getDiagnostico());
        return consultaInfo;
    }
}
