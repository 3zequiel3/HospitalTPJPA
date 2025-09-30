package DTO;

public record HistoriaClinicaDTO (String descripcion,String pacienteNombre) {
    public static HistoriaClinicaDTO fromEntity(Hospital.HistoriaClinica historiaClinica) {
        HistoriaClinicaDTO historiaClinicaDTO;
        if (historiaClinica != null) {
            historiaClinicaDTO = new HistoriaClinicaDTO(
                    historiaClinica.getDescripcion(),
                    historiaClinica.getPaciente() != null ? historiaClinica.getPaciente().getNombre() : null
            );
        } else {
            historiaClinicaDTO = null;
        }
        return historiaClinicaDTO;
    }

    @Override
    public String toString() {
        return "Historia Clinica: " + descripcion;
    }
}
