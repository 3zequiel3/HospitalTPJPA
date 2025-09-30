package DAOs;

import Conecction.ConexionJPA;
import Hospital.Paciente;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PacienteDAO implements DAOGenerico<Paciente> {
    private final EntityManager em = ConexionJPA.getEmf();
    @Override
    public void guardar(Paciente entidad) {
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
            System.out.println("Paciente guardado con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al guardar el paciente: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public Paciente buscarPorId(Long id) {
        Paciente paciente = null;
        try{
            paciente = em.find(Paciente.class,id);
            if(paciente == null){
                System.out.println("No se encontro el paciente con id: " + id);
            }else{
                System.out.println("Paciente encontrado con el id : " + id);
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar el paciente: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return paciente;
    }

    @Override
    public void actualizar(Paciente entidad) {
        try {
            em.getTransaction().begin();
            em.merge(entidad);
            em.getTransaction().commit();
            System.out.println("Paciente actualizado con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al actualizar el paciente: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(Paciente entidad) {
        try {
            em.getTransaction().begin();
            Paciente paciente = em.find(Paciente.class,entidad.getId());
            if(paciente != null){
                em.remove(paciente);
                entidad.eliminar();
                System.out.println("Paciente eliminado con exito");
            }else{
                System.out.println("No se encontro el paciente con id: " + entidad.getId());
            }
            em.getTransaction().commit();
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al eliminar el paciente: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public java.util.List<Paciente> buscarTodos() {
        List<Paciente> pacientes = null;
        try{
            pacientes = em.createQuery("SELECT p FROM Paciente p", Paciente.class).getResultList();
            System.out.println("Se encontraron " + pacientes.size() + " pacientes");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar los pacientes: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return pacientes;
    }

}
