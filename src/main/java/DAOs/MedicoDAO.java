package DAOs;

import Hospital.Medico;
import jakarta.persistence.EntityManager;
import Conecction.ConexionJPA;
import java.util.List;

public class MedicoDAO implements DAOGenerico<Medico>{
    private final EntityManager em = ConexionJPA.getEmf();
    @Override
    public void guardar(Medico entidad) {
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
            System.out.println("Medico guardado con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al guardar el medico: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public Medico buscarPorId(Long id) {
        Medico medico = null;
        try{
            medico = em.find(Medico.class,id);
            if(medico == null){
                System.out.println("No se encontro el medico con id: " + id);
            }else{
                System.out.println("Medico encontrado con el id : " + id);
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar el medico: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return medico;
    }

    @Override
    public void actualizar(Medico entidad) {
        try {
            em.getTransaction().begin();
            em.merge(entidad);
            em.getTransaction().commit();
            System.out.println("Medico actualizado con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al actualizar el medico: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(Medico entidad) {
        try {
            em.getTransaction().begin();
            Medico medico = em.find(Medico.class,entidad.getId());
            if(medico != null){
                em.remove(medico);
                entidad.eliminar();
                System.out.println("Medico eliminado con exito");
            }else{
                System.out.println("No se encontro el medico con id: " + entidad.getId());
            }
            em.getTransaction().commit();
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al eliminar el medico: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Medico> buscarTodos() {
        List<Medico> medicos;
        try {
            medicos = em.createQuery("SELECT s FROM Medico s", Medico.class).getResultList();
            if (medicos.isEmpty()) {
                System.out.println("No se encontraron medicos en la base de datos.");
            } else {
                System.out.println("Medicos encontrados: " + medicos.size());
            }
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al buscar los medicos: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return medicos;
    }
}
