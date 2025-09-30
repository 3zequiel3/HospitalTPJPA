package DTO;

import Hospital.Medico;

public record MedicoDTO(Long id, String nombre, String apellido, String especialidad, int edad, String matricula) {

    public static MedicoDTO fromEntity(Medico medico) {
        MedicoDTO medicoDTO;
        if(medico != null){
            medicoDTO = new MedicoDTO(
                    medico.getId(),
                    medico.getNombre(),
                    medico.getApellido(),
                    medico.getEspecialidad(),
                    medico.getEdad(),
                    medico.getMatricula()
            );
        }else{
            medicoDTO = null;
    }
        return medicoDTO;
    }
    @Override
    public String toString() {
        return "Medico: " + nombre + " " + apellido + " (" + especialidad + ")";
    }
    public static String toStringConsultas(Medico medico) {
        if (medico == null) return "Médico no encontrado";
        int cantidadConsultas = medico.getConsultas() != null ? medico.getConsultas().size() : 0;
        return medico.getNombre() + " " + medico.getApellido() + " - Consultas: " + cantidadConsultas;
    }

}
