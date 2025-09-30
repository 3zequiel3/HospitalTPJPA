package DTO;

public record MedicamentoDTO(String nombre, String droga, int pesoEnGramos) {
    public static MedicamentoDTO fromEntity(Hospital.Medicamento medicamento) {
        MedicamentoDTO medicamentoDTO;
        if (medicamento != null) {
            medicamentoDTO = new MedicamentoDTO(
                    medicamento.getNombre(),
                    medicamento.getDroga(),
                    medicamento.getPesoEnGramos()
            );
        } else {
            medicamentoDTO = null;
        }
        return medicamentoDTO;
    }

    @Override
    public String toString() {
        return String.format("Medicamento: %s, Droga: %s, Peso en gramos: %d", nombre, droga, pesoEnGramos);
    }
}
