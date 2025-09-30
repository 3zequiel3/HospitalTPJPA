package DAOs;

import Conecction.ConexionJPA;
import Hospital.Medicamento;
import jakarta.persistence.EntityManager;

import java.util.List;

public class MedicamentoDAO implements DAOGenerico<Medicamento> {
    private final EntityManager em = ConexionJPA.getEmf();
    @Override
    public void guardar(Medicamento entidad) {
        try {
            em.getTransaction().begin();
            em.persist(entidad);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al guardar el medicamento: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public Medicamento buscarPorId(Long id) {
        Medicamento medicamento = null;
        try {
            medicamento = em.find(Medicamento.class, id);
            if (medicamento == null) {
                System.out.println("No se encontro el medicamento con id: " + id);
            } else {
                System.out.println("Medicamento encontrado con el id : " + id);
            }
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al buscar el medicamento: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return medicamento;
    }

    @Override
    public void actualizar(Medicamento entidad) {
        try {
            em.getTransaction().begin();
            em.merge(entidad);
            em.getTransaction().commit();
            System.out.println("Medicamento actualizado con exito");
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al actualizar el medicamento: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(Medicamento entidad) {
        try {
            em.getTransaction().begin();
            Medicamento medicamento = em.find(Medicamento.class, entidad.getId());
            if (medicamento != null) {
                em.remove(medicamento);
                entidad.eliminar();
                System.out.println("Medicamento eliminado con exito");
            } else {
                System.out.println("No se encontro el medicamento con id: " + entidad.getId());
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al eliminar el medicamento: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Medicamento> buscarTodos() {
        List<Medicamento> medicamentos = null;
        try {
            medicamentos = em.createQuery("SELECT m FROM Medicamento m", Medicamento.class).getResultList();
            if (medicamentos.isEmpty()) {
                System.out.println("No se encontraron medicamentos");
            } else {
                System.out.println("Medicamentos encontrados: " + medicamentos.size());
            }
        } catch (RuntimeException e) {
            System.out.println("Se produjo un error al buscar los medicamentos: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return medicamentos;
    }
}
