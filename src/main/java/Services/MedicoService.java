package Services;

import DAOs.MedicoDAO;
import DTO.MedicoDTO;
import Hospital.Medico;

import java.util.List;
import java.util.stream.Collectors;

public class MedicoService{
    private final MedicoDAO medicoDAO = new MedicoDAO();

    public void guardarMedico(Medico medico){
        medicoDAO.guardar(medico);
    }
    public void actualizarMedico(Medico medico){
        medicoDAO.actualizar(medico);
    }
    public List<MedicoDTO> buscarMedicos(){
        return medicoDAO.buscarTodos()
                .stream()
                .map(MedicoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Medico buscarMedicoPorId(Long id){
        Medico medico = medicoDAO.buscarPorId(id);
        return medico!= null? medico:null;
    }
    public void eliminarMedico(Medico medico){
        medicoDAO.eliminar(medico);
    }

}
