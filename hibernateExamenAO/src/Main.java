import models.Alumno;
import models.AlumnoCurso;
import models.AlumnoCursoId;
import models.Curso;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {
// Leer uno por ID
            Alumno buscado = session.get(Alumno.class, 1);
            System.out.println(" R: Leído alumno: " +
                    buscado.getNombre());
// Leer todos (HQL)
            List<Alumno> lista = session.createQuery("from Alumno",
                    Alumno.class).list();
            System.out.println("Total alumnos: " + lista.size());
        }

        }
    }
