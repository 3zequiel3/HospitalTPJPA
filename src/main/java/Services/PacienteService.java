package Services;

import DAOs.PacienteDAO;
import DTO.PacienteDTO;
import Hospital.Paciente;

import java.util.List;

public class PacienteService {
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    public void guardarPaciente(Paciente paciente){
        pacienteDAO.guardar(paciente);
    }
    public void actualizarPaciente(Paciente paciente) {
        pacienteDAO.actualizar(paciente);
    }
    public Paciente buscarPacientePorId(Long id){
        Paciente paciente = pacienteDAO.buscarPorId(id);
        return paciente != null? paciente : null;
    }
    public void eliminarPaciente(Paciente paciente){
        pacienteDAO.eliminar(paciente);
    }
    public List<PacienteDTO> buscarPacientes(){
        return pacienteDAO.buscarTodos()
                .stream()
                .map(PacienteDTO::fromEntity)
                .toList();

    }
    public List<PacienteDTO> buscarPacientesMayoresA30(){
        List<PacienteDTO> pacientes = pacienteDAO.buscarTodos()
                .stream()
                .filter(p-> p.getEdad() > 30)
                .map(PacienteDTO::fromEntity)
                .toList();
        return pacientes;
    }


    public int calcularPromedioEdadPacientes(){
        List<Paciente> pacientes = pacienteDAO.buscarTodos();
        if(pacientes.isEmpty()){
            return 0;
        }
        int sumaEdades = pacientes.stream()
                .mapToInt(Paciente::getEdad)
                .sum();
        return sumaEdades / pacientes.size();
    }

    public List<PacienteDTO> listarPacientesMismaObraSocial(String obraSocial){
        List<PacienteDTO> pacientes = pacienteDAO.buscarTodos()
                .stream()
                .filter(p-> p.getObraSocial() != null && p.getObraSocial().equalsIgnoreCase(obraSocial))
                .map(PacienteDTO::fromEntity)
                .toList();
        return pacientes.isEmpty()? null: pacientes;
    }

}
