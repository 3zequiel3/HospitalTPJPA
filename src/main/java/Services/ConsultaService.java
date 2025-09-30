package Services;

import DAOs.ConsultaDAO;
import DTO.ConsultaDTO;
import Hospital.Consulta;

import java.util.List;

public class ConsultaService {
    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    public void guardarConsulta(Consulta consulta){
        consultaDAO.guardar(consulta);
    }
    public ConsultaDTO buscarConsultaPorId(Long id){
        Consulta consulta = consultaDAO.buscarPorId(id);
        return consulta != null? ConsultaDTO.fromEntity(consulta):null;
    }
    public void actualizarConsulta(Consulta consulta){
        consultaDAO.actualizar(consulta);
    }
    public void eliminarConsulta(Consulta consulta) {
        consultaDAO.eliminar(consulta);
    }
    public List<Consulta> listarConsultas(){
        return consultaDAO.buscarTodos()
                .stream()
                .toList();
    }

    public List<ConsultaDTO> buscarConsultasDeUnMedico(Long idMedico){
        List<ConsultaDTO> consultas = consultaDAO.buscarTodos()
                .stream()
                .filter(c -> c.getMedico() != null && c.getMedico().getId()==idMedico)
                .map(ConsultaDTO::fromEntity)
                .toList();
        return consultas;
    }

}
