import models.Alumno;
import models.Curso;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. CREATE (Crear un curso y un alumno)
        System.out.println("--- OPERACIÓN: CREATE ---");
        Long alumnoIdGenerated;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Curso cursoJava = new Curso("Programación Java", "Intermedio");
            session.persist(cursoJava); // Guardamos el curso primero

            Alumno nuevo = new Alumno("Ana García", "ana@email.com", 25, cursoJava);
            session.persist(nuevo);

            tx.commit();
            alumnoIdGenerated = nuevo.getId();
            System.out.println("Alumno guardado con ID: " + alumnoIdGenerated);
        }

        // 2. READ (Leer uno y leer todos)
        System.out.println("\n--- OPERACIÓN: READ ---");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Leer uno por ID
            Alumno a = session.get(Alumno.class, alumnoIdGenerated);
            if (a != null) {
                System.out.println("Leído: " + a.getNombre() + " - Curso: " + a.getCurso().getNombre());
            }

            // Leer todos
            List<Alumno> lista = session.createQuery("from Alumno", Alumno.class).list();
            System.out.println("Total en base de datos: " + lista.size());
        }

        // 3. UPDATE (Actualizar datos)
        System.out.println("\n--- OPERACIÓN: UPDATE ---");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Alumno aModificar = session.get(Alumno.class, alumnoIdGenerated);
            if (aModificar != null) {
                aModificar.setEmail("ana_nuevo_email@email.com");
                aModificar.setEdad(26);
                session.merge(aModificar); // Sincroniza los cambios
                System.out.println("Alumno actualizado: " + aModificar.getEmail());
            }

            tx.commit();
        }

        // 4. DELETE (Borrar un registro)
        System.out.println("\n--- OPERACIÓN: DELETE ---");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Alumno aEliminar = session.get(Alumno.class, alumnoIdGenerated);
            if (aEliminar != null) {
                session.remove(aEliminar);
                System.out.println("Alumno con ID " + alumnoIdGenerated + " eliminado.");
            }

            tx.commit();
        }

        // Cerrar la factoría al finalizar la app
        HibernateUtil.shutdown();
    }
}