package DAOs;

import Conecction.ConexionJPA;
import Hospital.HistoriaClinica;
import jakarta.persistence.EntityManager;

import java.util.List;


public class HistoriaClinicaDAO implements DAOGenerico<HistoriaClinica>{
    private final EntityManager em = ConexionJPA.getEmf();
    @Override
    public void guardar(HistoriaClinica entidad) {
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
            System.out.println("Historia Clinica guardada con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al guardar la Historia Clinica: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public HistoriaClinica buscarPorId(Long id) {
        HistoriaClinica historiaClinica = null;
        try{
            historiaClinica = em.find(HistoriaClinica.class,id);
            if(historiaClinica == null){
                System.out.println("No se encontro la Historia Clinica con id: " + id);
            }else{
                System.out.println("Historia Clinica encontrada con el id : " + id);
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar la Historia Clinica: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return historiaClinica;
    }

    @Override
    public void actualizar(HistoriaClinica entidad) {
        try {
            em.getTransaction().begin();
            em.merge(entidad);
            em.getTransaction().commit();
            System.out.println("Historia Clinica actualizada con exito");
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al actualizar la Historia Clinica: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(HistoriaClinica entidad) {
        try {
            em.getTransaction().begin();
            HistoriaClinica historiaClinica = em.find(HistoriaClinica.class,entidad.getId());
            if(historiaClinica != null){
                em.remove(historiaClinica);
                entidad.eliminar();
                System.out.println("Historia Clinica eliminada con exito");
            }else{
                System.out.println("No se encontro la Historia Clinica con id: " + entidad.getId());
            }
            em.getTransaction().commit();
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al eliminar la Historia Clinica: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<HistoriaClinica> buscarTodos() {
        List<HistoriaClinica> historiasClinicas = null;
        try{
            historiasClinicas = em.createQuery("SELECT h FROM HistoriaClinica h", HistoriaClinica.class).getResultList();
            if(historiasClinicas.isEmpty()){
                System.out.println("No se encontraron Historias Clinicas");
            }else{
                System.out.println("Historias Clinicas encontradas: " + historiasClinicas.size());
            }
        }catch (RuntimeException e){
            System.out.println("Se produjo un error al buscar las Historias Clinicas: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return historiasClinicas;
    }
}
