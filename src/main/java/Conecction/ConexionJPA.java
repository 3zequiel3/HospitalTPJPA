package Conecction;
import jakarta.persistence.*;
public class ConexionJPA {
    public static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidadPersistencia");

    public static EntityManager getEmf(){
        return emf.createEntityManager();
    }
}

