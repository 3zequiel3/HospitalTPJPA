package DAOs;
import Conecction.ConexionJPA;
import Hospital.Consulta;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ConsultaDAO implements DAOGenerico<Consulta> {
    private final EntityManager em = ConexionJPA.getEmf();
    @Override
    public void guardar(Consulta entidad) {
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
            System.out.println("Consulta guardada con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al guardar la consulta: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public Consulta buscarPorId(Long id) {
        Consulta consulta = null;
        try{
            consulta = em.find(Consulta.class,id);
            if(consulta == null){
                System.out.println("No se encontro la consulta con id: " + id);
            }else{
                System.out.println("Consulta encontrada con el id : " + id);
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar la consulta: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return consulta;
    }

    @Override
    public void actualizar(Consulta entidad) {
        try {
            em.getTransaction().begin();
            em.merge(entidad);
            em.getTransaction().commit();
            System.out.println("Consulta actualizada con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al actualizar la consulta: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(Consulta entidad) {
        try {
            em.getTransaction().begin();
            Consulta consulta = em.find(Consulta.class,entidad.getId());
            if(consulta != null){
                em.remove(consulta);
                entidad.eliminar();
                em.getTransaction().commit();
                System.out.println("Consulta eliminada con exito");
            }else{
                System.out.println("No se encontro la consulta con id: " + entidad.getId());
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al eliminar la consulta: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Consulta> buscarTodos() {
        List<Consulta> consultas = null;
        try{
            consultas = em.createQuery("FROM Consulta", Consulta.class).getResultList();
            if(consultas.isEmpty()){
                System.out.println("No se encontraron consultas en la base de datos");
            }else{
                System.out.println("Consultas encontradas: " + consultas.size());
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar las consultas: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return consultas;
    }
}
