package models;

import jakarta.persistence.*;
import org.hibernate.Hibernate;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Objects;

@Entity
@Table(name = "Alumno_Asignatura")
public class AlumnoCurso {
    @EmbeddedId
    private AlumnoCurso id;

    @MapsId("alumnoId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    @MapsId("asignaturaId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "asignatura_id", nullable = false)
    private Curso curso;

    public AlumnoCurso() {
    }

    public AlumnoCurso(Alumno alumno, Curso curso) {
        this.id = new AlumnoCurso();
        this.alumno = alumno;
        this.curso = curso;
    }

    public AlumnoCurso getId() {
        return id;
    }

    public void setId(AlumnoCurso id) {
        this.id = id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) !=
                Hibernate.getClass(o)) return false;
        AlumnoCursoId entity = (AlumnoCursoId) o;
        return Objects.equals(this.id, entity.getAlumnoId()) &&
                Objects.equals(this.getCurso(),
                        entity.getAlumnoId());
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, curso);
    }
}
